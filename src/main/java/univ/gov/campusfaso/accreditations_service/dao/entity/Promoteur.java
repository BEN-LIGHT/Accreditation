package univ.gov.campusfaso.accreditations_service.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.ETypePromoteur;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="promoteur")
public class Promoteur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_promoteur")
    private Long idPromoteur;

    @Column(name = "nom_promoteur")
    private String nomPromoteur;

    @Column(name = "prenom_promoteur")
    private String prenomPromoteur;

    @OneToMany(mappedBy = "promoteur",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DemandeAutorisation> demandeAutorisations;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_promoteur")
    private ETypePromoteur typePromoteur;

}
