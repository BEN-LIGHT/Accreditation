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
@Table(name="annee")
public class Annee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_annee")
    private Long idAnnee;

    @Column(name = "libelle_annee")
    private String libelleAnnee;

    @OneToMany(mappedBy = "annee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SessionAccreditation> sessionAccreditations = new ArrayList<>();

    @OneToMany(mappedBy = "annee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DossierSuivi> dossierSuivis = new ArrayList<>();


}
