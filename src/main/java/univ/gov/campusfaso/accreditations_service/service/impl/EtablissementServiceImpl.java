package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Etablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.Promoteur;
import univ.gov.campusfaso.accreditations_service.dao.entity.Statut;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeEtablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatut;
import univ.gov.campusfaso.accreditations_service.dao.repository.EtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.PromoteurRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.TypeEtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.TypeRechercheRepository;
import univ.gov.campusfaso.accreditations_service.dto.EtablissementDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.EtablissementService;
import univ.gov.campusfaso.accreditations_service.utils.DateFormatter;
import univ.gov.campusfaso.accreditations_service.utils.DtoNullException;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EtablissementServiceImpl implements EtablissementService {
	
	private final EtablissementRepository etablissementRepository;
	private final PromoteurRepository promoteurRepository;
	private final TypeRechercheRepository typeRechercheRepository;
	private final TypeEtablissementRepository typeEtablissementRepository;
	private final DateFormatter dateFormatter;
	private final DtoNullException dtoNullException;
	private final Mapper mapper;
	
	@Override
	public List<EtablissementDTO> findAll() {
		return etablissementRepository.findAll()
					   .stream()
					   .map(this::mapToDTO)
					   .collect(Collectors.toList());
		
	}
	
	@Override
	public EtablissementDTO findById(Long id) {
		Etablissement etablissement = etablissementRepository.findById(id)
											  .orElseThrow(() -> new ResourceNotFoundException("Etablissement nont found with id:" + id));
		return mapToDTO(etablissement);
		
	}
	
	@Override
	public EtablissementDTO create(EtablissementDTO createEtablissementDTO) {
		dtoNullException.dtoNull(createEtablissementDTO);
		if (createEtablissementDTO.getIdEtablissement() != null) {
			throw new IllegalArgumentException("Pas de id requis");
		}
		Long idPromoteur = createEtablissementDTO.getPromoteur().getIdPromoteur();
		Long idTypeRecherche = createEtablissementDTO.getTypeRecherche().getIdTypeRecherche();
		Long idTypeEtablissement = createEtablissementDTO.getTypeEtablissement().getIdTypeEtablissement();
		
		typeEtablissementRepository.findById(idTypeEtablissement)
				.orElseThrow(() -> new ResourceNotFoundException("typeRecherche not found with id:" + idTypeEtablissement));
		typeRechercheRepository.findById(idTypeRecherche)
				.orElseThrow(() -> new ResourceNotFoundException("typeRecherche not found with id:" + idTypeRecherche));
		promoteurRepository.findById(idPromoteur)
				.orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id:" + idPromoteur));
		
		Etablissement etablissement = mapper.map(createEtablissementDTO, Etablissement.class);
		etablissement = etablissementRepository.save(etablissement);
		return mapToDTO(etablissement);
		
	}
	
	@Override
	public EtablissementDTO update(Long id, EtablissementDTO updateEtablissementDTO) {
		if (!etablissementRepository.existsById(id) || updateEtablissementDTO.getIdEtablissement() != id) {
			throw new ResourceNotFoundException("Etablissement nont found with id:" + id);
		}
		
		Etablissement etablissement = mapper.map(updateEtablissementDTO, Etablissement.class);
		etablissement = etablissementRepository.save(etablissement);
		return mapToDTO(etablissement);
		
	}
	
	@Override
	public void delete(Long id) {
		Etablissement etablissement = etablissementRepository.findById(id)
											  .orElseThrow(() -> new ResourceNotFoundException("Etablissement not found with id: " + id));
		etablissement.setStatut(new Statut(EStatut.INACTIF));
		etablissement.setLastModifiedDate(Instant.now());
		etablissementRepository.save(etablissement);
	}
	
	private EtablissementDTO mapToDTO(Etablissement etablissement) {
		EtablissementDTO dto = new EtablissementDTO();
		if (etablissement != null) {
			dto = mapper.map(etablissement, EtablissementDTO.class);
			String dateCreation = dateFormatter.getLocalDateString(dto.getDateCreation());
			dto.setDateCreationString(dateCreation);
		}
		return dto;
	}
}
