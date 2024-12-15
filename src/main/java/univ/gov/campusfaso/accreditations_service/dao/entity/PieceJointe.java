package univ.gov.campusfaso.accreditations_service.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ManyToAny;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="piece_jointe")
public class PieceJointe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_piece_jointe")
    private Long idPieceJointe;

    @Column(name = "libelle_piece_jointe")
    private String libellePieceJointe;

    @Column(name = "chemin_piece_jointe")
    private String cheminPieceJointe;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_categorie_piece_jointe")
    private CategoriePieceJointe categoriePieceJointe;

    @ManyToOne(optional = true)
    @JoinColumn(name = "id_damande_autorisation")
    private DemandeAutorisation demandeAutorisation;

    @ManyToOne(optional = true)
    @JoinColumn(name = "id_dossier_suivi")
    private DossierSuivi dossierSuivi;
}
