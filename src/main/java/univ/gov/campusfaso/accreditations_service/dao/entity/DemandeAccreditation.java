package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EAvis;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutDemande;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "demande_accreditation")
public class DemandeAccreditation extends AbstractAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_damande_autorisation")
    private Long idDemandeAutorisation;

    @Column(name = "libelle_demande")
    private String libelleDemande;

    @Column(name = "date_soumission")
    private Date dateSoumission;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_demande")
    private EStatutDemande statutDemande;

    @Enumerated(EnumType.STRING)
    @Column(name = "avis")
    private EAvis avis;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_type_demande")
    private TypeDemande typeDemande;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_promoteur")
    private Promoteur promoteur;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_etablissement")
    private Etablissement etablissement;

}
