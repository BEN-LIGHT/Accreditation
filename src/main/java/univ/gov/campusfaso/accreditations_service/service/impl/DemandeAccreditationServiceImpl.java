package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import univ.gov.campusfaso.accreditations_service.dao.entity.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatut;
import univ.gov.campusfaso.accreditations_service.dao.repository.*;
import univ.gov.campusfaso.accreditations_service.dto.*;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.*;
import univ.gov.campusfaso.accreditations_service.utils.DateFormatter;
import univ.gov.campusfaso.accreditations_service.exception.DtoNullException;

import java.io.IOException;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.List;
import java.util.Map;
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
	private final DtoNullException dtoNullException;
	private final PromoteurService promoteurService;
	private final EtablissementService etablissementService;
	private final DocumentService documentService;
	private final TypeRechercheService typeRechercheService;
	private final TypeDemandeService typeDemandeService;
	private final TypeDocumentService typeDocumentService;
	private final TypeEtablissementService typeEtablissementService;
	private final SessionAccreditationService sessionAccreditationService;
	
	@Value("${storage.location.document:/uploads/demandes}")
	private String uploadDir;
	
	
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
	public DemandeAccreditationDTO createSimple(DemandeAccreditationDTO createDemandeAccreditationDTO) {
		dtoNullException.dtoNull(createDemandeAccreditationDTO);
		Long idTypeDemande = createDemandeAccreditationDTO.getTypeDemande().getIdTypeDemande();
		Long idPromoteur = createDemandeAccreditationDTO.getPromoteur().getIdPromoteur();
		Long idEtablissement = createDemandeAccreditationDTO.getEtablissement().getIdEtablissement();
		
		typeDemandeRepository.findById(idTypeDemande)
				.orElseThrow(() -> new ResourceNotFoundException("TypeDemande not found with id: " + idTypeDemande));
		
		promoteurRepository.findById(idPromoteur)
				.orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id" + idPromoteur));
		
		etablissementRepository.findById(idEtablissement)
				.orElseThrow(() -> new ResourceNotFoundException("Etablissement not found with id" + idEtablissement));
		DemandeAccreditation demandeAccreditation = mapper.map(createDemandeAccreditationDTO, DemandeAccreditation.class);
		return mapToDTO(demandeAccreditationRepository.save(demandeAccreditation));
	}
	
	@Override
	public DemandeAccreditationDTO update(Long id, DemandeAccreditationDTO updateDemandeAccreditationDTO) {
		
		if (!demandeAccreditationRepository.existsById(id) || updateDemandeAccreditationDTO.getIdDemandeAccreditation() != id) {
			throw new ResourceNotFoundException("session not found with id:" + id);
		}
		DemandeAccreditation demandeAccreditation = mapper.map(updateDemandeAccreditationDTO, DemandeAccreditation.class);
		demandeAccreditation = demandeAccreditationRepository.save(demandeAccreditation);
		return mapToDTO(demandeAccreditation);
	}
	
	/**
	 * @param createDemandeDTO, documentJoints, metadata
	 */
	@Override
	public String createDemandeAccreditation(CreateDemandeDTO createDemandeDTO, MultipartFile[] documentJoints, Map<String, String> metadata) throws IOException {
		dtoNullException.dtoNull(createDemandeDTO);
		System.out.println(1);
		TypeDemandeDTO typeDemandeDTO = typeDemandeService.findById(createDemandeDTO.getIdTypeDemandeAccreditation());
		TypeEtablissementDTO typeEtablissementDTO = typeEtablissementService.findById(createDemandeDTO.getIdTypeEtablissement());
		TypeRechercheDTO typeRechercheDTO = typeRechercheService.findById(createDemandeDTO.getIdTypeRecherche());
		List<DocumentDTO> documentDTOs = createDemandeDTO.getDocumentDTOS();
		
		/*
		Vérifie si le nombre de documents joints correspondant à celui du type de la demande(
		céation, ouverture, etc...)
		* */
		System.out.println(2);
		
		System.out.println(3);
		//Renseignement champs promoteurs
		PromoteurDTO promoteurDTO = mapper.map(createDemandeDTO, PromoteurDTO.class);
		
		//creation de promoteur
		promoteurDTO = promoteurService.create(promoteurDTO);
		System.out.println("promoteur ok");
		//creation etablissement
		EtablissementDTO etablissementDTO = mapper.map(createDemandeDTO, EtablissementDTO.class);
		etablissementDTO.setTypeEtablissement(typeEtablissementDTO);
		etablissementDTO.setTypeRecherche(typeRechercheDTO);
		etablissementDTO.setPromoteur(promoteurDTO);
		etablissementDTO = etablissementService.create(etablissementDTO);
		System.out.println("etablissement Ok");
		//creation pour la demande
		DemandeAccreditationDTO demandeAccreditationDTO = new DemandeAccreditationDTO();
		SessionAccreditationDTO sessionAccreditationDTO = sessionAccreditationService.getLatestSession();
		demandeAccreditationDTO.setLibelleDemande(createDemandeDTO.getLibelleDemande());
		demandeAccreditationDTO.setStatutDemande(createDemandeDTO.getStatutDemande());
		demandeAccreditationDTO.setSessionAccreditation(sessionAccreditationDTO);
		demandeAccreditationDTO.setTypeDemande(typeDemandeDTO);
		demandeAccreditationDTO.setPromoteur(promoteurDTO);
		demandeAccreditationDTO.setEtablissement(etablissementDTO);
		demandeAccreditationDTO = createSimple(demandeAccreditationDTO);
		System.out.println("createDemandeAccreditation");
		//set des documents de la demande
		String folderPath = String.valueOf(Paths.get(uploadDir,
				String.valueOf(demandeAccreditationDTO.getIdDemandeAccreditation())));
		System.out.println(folderPath);
		documentService.saveDocument(demandeAccreditationDTO, documentJoints, metadata, folderPath);
		return "Creation Ok";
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
