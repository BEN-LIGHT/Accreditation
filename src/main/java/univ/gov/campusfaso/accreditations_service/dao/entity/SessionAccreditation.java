package univ.gov.campusfaso.accreditations_service.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EEtatSession;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="session")
public class SessionAccreditation {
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

    /*@OneToMany(mappedBy = "session")
    private List<SessionAccreditation> sessionAccreditations = new ArrayList<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_annee")
    private Annee annee;

     */

}
