package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EAvis;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutDemande;

import javax.persistence.*;
import java.time.Instant;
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
	@Column(name = "id_demande_accréditation")
	private Long idDemandeAccreditation;
	
	@Column(name = "libelle_demande")
	private String libelleDemande;
	
	@Column(name = "date_soumission")
	private Instant dateSoumission = Instant.now();
	
	@Enumerated(EnumType.STRING)
	@Column(name = "statut_demande")
	private EStatutDemande statutDemande;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "avis")
	private EAvis avis;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_session")
	private SessionAccreditation sessionAccreditation;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_type_demande")
	private TypeDemande typeDemande;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_promoteur")
	private Promoteur promoteur;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_etablissement")
	private Etablissement etablissement;
	
	@OneToMany(mappedBy = "demandeAccreditation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Document> documents;
	
	@OneToMany(mappedBy = "demandeAccreditation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Notification> notifications;
	
}
