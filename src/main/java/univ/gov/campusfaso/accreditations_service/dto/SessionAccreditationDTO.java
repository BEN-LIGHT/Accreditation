package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SessionAccreditationDTO {
    private Long idSession;
    private String libelleSession;
    private String descriptionSession;
    private Date dateOuverture;
    private Date dateFermeture;
    private Long idAnnee;
}
