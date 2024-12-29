package univ.gov.campusfaso.accreditations_service.dto;


import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EAvis;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutDemande;

import java.time.Instant;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DemandeAccreditationDTO {
	
	private Long idDemandeAutorisation;
	private String libelleDemande;
	private Instant dateSoumission;
	private String dateSoumissionString;
	private EStatutDemande statutDemande;
	private EAvis avis;
	private SessionAccreditationDTO sessionAccreditationDTO;
	private TypeDemandeDTO typeDemande;
	private PromoteurDTO promoteur;
	private EtablissementDTO etablissement;
	
}

