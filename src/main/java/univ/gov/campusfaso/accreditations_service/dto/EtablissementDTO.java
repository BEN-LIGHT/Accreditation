package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutEtablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutJuridique;

import java.time.LocalDate;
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

    private String lienArreteCreation;

    private EStatutEtablissement statutEtablissement;

    private PromoteurDTO promoteur;

    private TypeEtablissementDTO typeEtablissement;

    private TypeRechercheDTO typeRecherche;

    //private List<DemandeAccreditationDTO> demandeAccreditations;

    //private List<DocumentDTO> documents;

    //private List<DossierSuiviDTO> dossierSuivis;

    private ResponsableEtablissementDTO responsableEtablissement;

}
