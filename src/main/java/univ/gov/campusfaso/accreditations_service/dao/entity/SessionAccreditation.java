package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EEtatSession;

import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="session")
public class SessionAccreditation extends  AbstractAuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_session")
    private Long idSession;

    @Column(name = "libelle_session")
    private String libelleSession;

    @Column(name = "description_session")
    private String descriptionSession;

    @Column(name="dateOuverture")
    private Date dateOuverture;

    @Column(name="dateFermeture")
    private Date dateFermeture;

    @Enumerated(EnumType.STRING)
    private EEtatSession etatSession;

}
