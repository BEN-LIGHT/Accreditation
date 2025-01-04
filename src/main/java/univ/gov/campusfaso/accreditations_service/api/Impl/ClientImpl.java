package univ.gov.campusfaso.accreditations_service.api.Impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.api.IClient;
import univ.gov.campusfaso.accreditations_service.dto.*;
import univ.gov.campusfaso.accreditations_service.service.*;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClientImpl implements IClient {
	private final PromoteurService promoteurService;
	private final EtablissementService etablissementService;
	private final DemandeAccreditationService demandeAccreditationService;
	private final DocumentService documentService;
	private final TypeRechercheService typeRechercheService;
	private final TypeDemandeService typeDemandeService;
	private final TypeDocumentService typeDocumentService;
	private final TypeEtablissementService typeEtablissementService;
	private final Mapper mapper;
	
	/**
	 * @param createDemandeDTO
	 */
	@Override
	public void createDemandeAccreditation(CreateDemandeDTO createDemandeDTO) {
		
		List<DocumentDTO> documentDTOs = new ArrayList<>();
		
		//Renseignement champs promoteurs
		PromoteurDTO promoteurDTO = mapper.map(createDemandeDTO, PromoteurDTO.class);
		/*promoteurDTO.setNomPromoteur(createDemandeDTO.getNomPromoteur());
		promoteurDTO.setPrenomPromoteur(createDemandeDTO.getPrenomPromoteur());
		promoteurDTO.setGradePromoteur(createDemandeDTO.getGradePromoteur());
		promoteurDTO.setTelephone(createDemandeDTO.getTelephone());
		promoteurDTO.setEmail(createDemandeDTO.getEmail());
		promoteurDTO.setAdresse(createDemandeDTO.getAdresse());
		promoteurDTO.setTypePromoteur(createDemandeDTO.getTypePromoteur());
		*/
		//creation de promoteur
		promoteurDTO = promoteurService.create(promoteurDTO);
		
		//Renseignement champs etablissement
		EtablissementDTO etablissementDTO = mapper.map(createDemandeDTO, EtablissementDTO.class);
		TypeEtablissementDTO typeEtablissementDTO = typeEtablissementService.findById(createDemandeDTO.getIdTypeEtablissement());
		TypeRechercheDTO typeRechercheDTO = typeRechercheService.findById(createDemandeDTO.getIdTypeRecherche());
		/*etablissementDTO.setNomEtablissement(createDemandeDTO.getNomEtablissemnt());
		etablissementDTO.setSigle(createDemandeDTO.getSigle());
		etablissementDTO.setStatutJuridique(createDemandeDTO.getStatutJuridique());
		etablissementDTO.setRegion(createDemandeDTO.getRegion());
		etablissementDTO.setProvince(createDemandeDTO.getProvince());
		etablissementDTO.setCommune(createDemandeDTO.getCommune());
		etablissementDTO.setAdresse(createDemandeDTO.getAdresseEtablissement());
		etablissementDTO.setTelephone(createDemandeDTO.getTelephoneEtablissement());
		etablissementDTO.setFax(createDemandeDTO.getFax());
		etablissementDTO.setSiteWeb(createDemandeDTO.getSiteWeb());
		etablissementDTO.setEmail(createDemandeDTO.getEmailEtablissement());
		etablissementDTO.setDateCreation(createDemandeDTO.getDateCreation());
		etablissementDTO.setLienArreteCreation(createDemandeDTO.getLienArreteCreation());
		etablissementDTO.setStatutEtablissement(createDemandeDTO.getStatutEtablissement());
		*/
		etablissementDTO.setTypeEtablissement(typeEtablissementDTO);
		etablissementDTO.setTypeRecherche(typeRechercheDTO);
		etablissementDTO.setPromoteur(promoteurDTO);
		etablissementDTO = etablissementService.create(etablissementDTO);
		
		//renseignement pour la demande
		DemandeAccreditationDTO demandeAccreditationDTO = new DemandeAccreditationDTO();
		TypeDemandeDTO typeDemandeDTO = typeDemandeService.findById(createDemandeDTO.getIdTypeDemandeAccreditation());
		demandeAccreditationDTO.setLibelleDemande(createDemandeDTO.getLibelleDemande());
		demandeAccreditationDTO.setStatutDemande(createDemandeDTO.getStatutDemande());
		demandeAccreditationDTO.setTypeDemande(typeDemandeDTO);
		demandeAccreditationDTO.setPromoteur(promoteurDTO);
		demandeAccreditationDTO.setEtablissement(etablissementDTO);
		
		
	}
	
}
