package univ.gov.campusfaso.accreditations_service.dao.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EEtatSession;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "session_accreditation")
public class SessionAccreditation extends AbstractAuditingEntity {
	
	@OneToMany(mappedBy = "sessionAccreditation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	List<DemandeAccreditation> demandeAccreditations;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_session")
	private Long idSession;
	@Column(name = "libelle_session")
	private String libelleSession;
	@Column(name = "description_session")
	private String descriptionSession;
	@Column(name = "dateOuverture")
	
	private LocalDate dateOuverture;
	@Column(name = "dateFermeture")
	private LocalDate dateFermeture;
	@ManyToOne(optional = false)
	
	@JoinColumn(name = "id_annéé")
	private Annee annee;
	@Enumerated(EnumType.STRING)
	private EEtatSession etatSession;
	
}
