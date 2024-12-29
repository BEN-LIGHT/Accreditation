package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SessionAccreditationDTO {
	private Long idSession;
	private String libelleSession;
	private String descriptionSession;
	private LocalDate dateOuverture;
	private LocalDate dateFermeture;
	private String dateFermetureString;
	private String dateOuvertureString;
	private AnneeDTO Annee;
	private List<DemandeAccreditationDTO> demandeAccreditationDTOS;
	
	
}
