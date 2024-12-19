package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ResponsableEtablissementDTO {

    private Long idResponsableEtablissement;

    private String nom;

    private String prenom;

    private String titre;

    private String grade;

    private String telephone;

    private String email;

}
