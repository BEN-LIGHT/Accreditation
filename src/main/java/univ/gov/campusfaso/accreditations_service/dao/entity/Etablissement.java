package univ.gov.campusfaso.accreditations_service.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="etablissement")
public class Etablissement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_etablissement")
    private Long idEtablissement;

    @Column(name = "libelle_etablissement")
    private String libelleEtablissement;

    @Column(name = "description_etablissement")
    private String descriptionEtablissement;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_promoteur")
    private Promoteur promoteur;

    @OneToMany(mappedBy = "Etablissement", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DemandeAccreditation> demandeAccreditations;

    @OneToMany(mappedBy = "Etablissement", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DossierSuivi> dossierSuivis;


}
