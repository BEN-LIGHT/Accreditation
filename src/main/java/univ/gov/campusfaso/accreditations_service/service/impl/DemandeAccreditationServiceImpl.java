package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatut;
import univ.gov.campusfaso.accreditations_service.dao.repository.*;
import univ.gov.campusfaso.accreditations_service.dto.DemandeAccreditationDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DemandeAccreditationService;
import univ.gov.campusfaso.accreditations_service.utils.DateFormatter;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DemandeAccreditationServiceImpl implements DemandeAccreditationService {
	private final DemandeAccreditationRepository demandeAccreditationRepository;
	private final TypeDemandeRepository typeDemandeRepository;
	private final PromoteurRepository promoteurRepository;
	private final EtablissementRepository etablissementRepository;
	private final Mapper mapper;
	private final DateFormatter dateFormatter;
	
	@Override
	public List<DemandeAccreditationDTO> findAll() {
		return demandeAccreditationRepository.findAll().
					   stream()
					   .map(this::mapToDTO)
					   .collect(Collectors.toList());
	}
	
	@Override
	public DemandeAccreditationDTO findById(Long id) {
		DemandeAccreditation demandeAccreditation = demandeAccreditationRepository.findById(id).
															orElseThrow(() -> new ResourceNotFoundException("Demande non trouvée" + id));
		return mapToDTO(demandeAccreditation);
	}
	
	@Override
	public DemandeAccreditationDTO create(DemandeAccreditationDTO createDemandeAccreditationDTO) {
		System.out.printf("1");
		Long idTypeDemande = createDemandeAccreditationDTO.getTypeDemande().getIdTypeDemande();
		Long idPromoteur = createDemandeAccreditationDTO.getPromoteur().getIdPromoteur();
		Long idEtablissement = createDemandeAccreditationDTO.getEtablissement().getIdEtablissement();
		
		typeDemandeRepository.findById(idTypeDemande)
				.orElseThrow(() -> new ResourceNotFoundException("TypeDemande not found with id: " + idTypeDemande));
		System.out.printf("2");
		
		promoteurRepository.findById(idPromoteur)
				.orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id" + idPromoteur));
		System.out.println("3");
		
		etablissementRepository.findById(idEtablissement)
				.orElseThrow(() -> new ResourceNotFoundException("Etablissement not found with id" + idEtablissement));
		System.out.println("4");
		DemandeAccreditation demandeAccreditation = mapper.map(createDemandeAccreditationDTO, DemandeAccreditation.class);
		System.out.println("5");
		return mapToDTO(demandeAccreditationRepository.save(demandeAccreditation));
	}
	
	@Override
	public DemandeAccreditationDTO update(Long id, DemandeAccreditationDTO updateDemandeAccreditationDTO) {
		System.out.println(1);
		if (!demandeAccreditationRepository.existsById(id) || updateDemandeAccreditationDTO.getIdDemandeAccreditation() != id) {
			throw new ResourceNotFoundException("session not found with id:" + id);
		}
		System.out.println(2);
		DemandeAccreditation demandeAccreditation = mapper.map(updateDemandeAccreditationDTO, DemandeAccreditation.class);
		System.out.println(3);
		demandeAccreditation = demandeAccreditationRepository.save(demandeAccreditation);
		return mapToDTO(demandeAccreditation);
	}
	
	@Override
	public void delete(Long id) {
		DemandeAccreditation demandeAccreditation = demandeAccreditationRepository.findById(id)
															.orElseThrow(() -> new ResourceNotFoundException("Demande accreditation not found with id: " + id));
		demandeAccreditation.setStatut(new Statut(EStatut.INACTIF));
		demandeAccreditation.setLastModifiedDate(Instant.now());
		demandeAccreditationRepository.save(demandeAccreditation);
	}
	
	private DemandeAccreditationDTO mapToDTO(DemandeAccreditation demandeAccreditation) {
		DemandeAccreditationDTO dto = new DemandeAccreditationDTO();
		if (demandeAccreditation != null) {
			dto = mapper.map(demandeAccreditation, DemandeAccreditationDTO.class);
			String date = dateFormatter.getInstantDateString(demandeAccreditation.getDateSoumission());
			dto.setDateSoumissionString(date);
		}
		return dto;
	}
}
