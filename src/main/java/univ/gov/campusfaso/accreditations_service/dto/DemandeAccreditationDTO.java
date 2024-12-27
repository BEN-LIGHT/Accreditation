package univ.gov.campusfaso.accreditations_service.dto;


import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.Etablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.Promoteur;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDemande;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EAvis;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.EStatutDemande;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DemandeAccreditationDTO {

    private Long idDemandeAutorisation;

    private String libelleDemande;

    private Instant dateSoumission;

    private String dateSoumissionString;

    private EStatutDemande statutDemande;

    private EAvis avis;

    private TypeDemandeDTO typeDemande;

    private PromoteurDTO promoteur;

    private EtablissementDTO etablissement;

}

