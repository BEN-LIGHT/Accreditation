package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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

    private LocalDate dateNomination;

    private String dateNominationString;

    private String telephone;

    private String email;

}
