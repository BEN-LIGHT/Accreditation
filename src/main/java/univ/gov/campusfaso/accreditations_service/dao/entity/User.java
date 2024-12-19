package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.ERole;

import javax.persistence.*;

@Entity
@Getter
@Setter
@Table(name = "users")
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class User extends AbstractAuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "secure_user_seq_generator")
    @SequenceGenerator(name = "secure_user_seq_generator",
            sequenceName = "seq_secure_user", initialValue = 1000000000, allocationSize = 1)
    @EqualsAndHashCode.Include
    /**
     * identifiant.
     */
    @Column(name = "id")
    private Long id;
    /**
     * Nom du soumissionnaire.
     */
    @Column(name = "nom")
    private String nom;
    /**
     * Prenom du soumissionnaire.
     */
    @Column(name = "prenom")
    private String prenom;
    /**
     * nom utilisateur.
     */
    @Column(name = "username", unique = true)
    private String userName;
    /**
     * Mot de passe.
     */
    @Column(name = "password")
    private String password;
    /**
     * Status
     */
    @Column(name = "active")
    private boolean active;
    /**
     * adresse mail
     */
    @Column(name = "email", unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private ERole role;
    /**
     * Candidat lié a l'utilisateur?
     */
    /*@JoinColumn(name = "candidat")
    @ManyToOne
    private Candidat candidat;*/
}
