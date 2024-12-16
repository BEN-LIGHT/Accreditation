package univ.gov.campusfaso.accreditations_service.dto;

import jakarta.persistence.*;
import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.Session;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EEtatSession;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SessionDTO {
    private Long idSession;
    private String libelleSession;
    private String descriptionSession;
    private Date dateOuverture;
    private Date dateFermeture;
    private Long idAnnee;
}
