package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DossierSuiviDTO {
    private Long idDossierSuivi;
    private String libelleDossierSuivi;
    private String description;
    //private Long idAnnee;
    private Long idEtablissement;

}
