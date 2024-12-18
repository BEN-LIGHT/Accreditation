package univ.gov.campusfaso.accreditations_service.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="dossier_suivi")
public class DossierSuivi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dossier_suivi")
    private Long idDossierSuivi;

    @Column(name = "libelle_dossier_suivi")
    private String libelleDossierSuivi;

    @Column(name = "desciption_dossier_suivi")
    private String descriptionDossierSuivi;

    @OneToMany(mappedBy = "dossier_suivi", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PieceJointe> pieceJointes = new ArrayList<>();

   /* @ManyToOne(optional = false)
    @JoinColumn(name = "id_annee")
    private Annee annee;

    */

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

}
