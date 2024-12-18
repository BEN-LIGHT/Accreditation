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
@Table(name="categorie_piece_jointe")
public class CategoriePieceJointe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categorie_piece_jointe")
    private Long idCategorie;

    @Column(name = "libelle_categorie")
    private String libelleCategorie;

    @OneToMany(mappedBy = "piece_jointe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PieceJointe> pieceJointes = new ArrayList<>();

}
