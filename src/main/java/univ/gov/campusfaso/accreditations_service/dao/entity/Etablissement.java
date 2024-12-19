package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutEtablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutJuridique;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="etablissement")
public class Etablissement  extends  AbstractAuditingEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_etablissement")
    private Long idEtablissement;

    @Column(name = "nom")
    private String nom;

    @Column(name = "sigle")
    private String sigle;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_juridique")
    private EStatutJuridique statutJuridique;

    @Column(name = "region")
    private String region;

    @Column(name = "province")
    private String province;

    @Column(name = "commune")
    private String commune;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "fixe")
    private String fixe;

    @Column(name = "site_web")
    private String siteWeb;

    @Column(name = "email")
    private String email;

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @Column(name = "lien_arrete_creation")
    private String lienArreteCreation;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_etablissement")
    private EStatutEtablissement statutEtablissement;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_promoteur")
    private Promoteur promoteur;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_responsable_etablissement")
    private ResponsableEtablissement responsableEtablissement;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_type_etablissement")
    private TypeEtablissement typeEtablissement;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_type_recherche")
    private TypeEtablissement typeRecherche;

    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DemandeAccreditation> demandeAccreditations;

    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Document> documents;

    @OneToMany(mappedBy = "etablissement", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DossierSuivi> dossierSuivis;


}
