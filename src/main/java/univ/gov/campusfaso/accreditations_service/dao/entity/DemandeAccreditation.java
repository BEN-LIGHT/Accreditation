package univ.gov.campusfaso.accreditations_service.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="demande_autorisation")
public class DemandeAccreditation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_damande_autorisation")
    private Long idDemandeAutorisation;

    @Column(name = "libelle_demande")
    private String libelleDemande;

    @Column(name = "date_depot")
    private Date dateDepot;

    @OneToMany(mappedBy = "piece_jointe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PieceJointe> pieceJointes = new ArrayList<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_type_demande")
    private TypeDemande typeDemande;

    /*
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_session")
    private SessionAccreditation sessionAccreditation;

     */

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_promoteur")
    private Promoteur promoteur;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

}
