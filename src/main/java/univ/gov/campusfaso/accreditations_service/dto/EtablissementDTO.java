package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutEtablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutJuridique;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EtablissementDTO {

    private Long idEtablissement;

    private String nom;

    private String sigle;

    private EStatutJuridique statutJuridique;

    private String region;

    private String province;

    private String commune;

    private String adresse;

    private String telephone;

    private String fixe;

    private String siteWeb;

    private String email;

    private LocalDate dateCreation;

    private String dateCreationString;

    private String lienArreteCreation;

    private EStatutEtablissement statutEtablissement;

    private List<DemandeAccreditation> demandeAccreditations;

    private List<Document> documents;

    private List<DossierSuivi> dossierSuivis;

    private Long idPromoteur;

    private Long idTypeEtablissement;

    private Long idTypeRecherche;

    private Long idResponsableEtablissement;


}
