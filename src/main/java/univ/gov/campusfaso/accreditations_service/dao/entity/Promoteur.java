package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.ETypePromoteur;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "promoteur")
public class Promoteur extends AbstractAuditingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promoteur")
    private Long idPromoteur;

    @Column(name = "nom_promoteur")
    private String nomPromoteur;

    @Column(name = "prenom_promoteur")
    private String prenomPromoteur;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "description_promoteur")
    private String descriptionPromoteur;

    @Column(name = "email")
    private String email;

    @Column(name = "adresse")
    private String adresse;

    @OneToMany(mappedBy = "promoteur", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DemandeAccreditation> demandeAccreditations = new ArrayList<>();
    ;

    @OneToMany(mappedBy = "promoteur", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Etablissement> etablissements = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "type_promoteur")
    private ETypePromoteur typePromoteur;

}
