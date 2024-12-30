package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DossierSuiviDTO {
	
	private Long idDossierSuivi;
	private String libelleDossierSuivi;
	private String description;
	private EtablissementDTO etablissement;
	private AnneeDTO anneeDTO;
	private List<DocumentDTO> documentDTOS;
	
}
