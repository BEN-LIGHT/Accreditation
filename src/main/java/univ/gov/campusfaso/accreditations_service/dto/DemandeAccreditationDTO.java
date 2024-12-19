package univ.gov.campusfaso.accreditations_service.dto;


import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.Etablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.Promoteur;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDemande;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EAvis;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutDemande;

import javax.persistence.*;
import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DemandeAccreditationDTO {

    private Long idDemandeAutorisation;

    private String libelleDemande;

    private Date dateSoumission;

    private EStatutDemande statutDemande;

    private EAvis avis;

    private TypeDemande typeDemande;

    private Promoteur promoteur;

    private Etablissement etablissement;


}

