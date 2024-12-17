package univ.gov.campusfaso.accreditations_service.dto;


import lombok.*;

import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class DemandeAccreditationDTO {
    private Long idDemandeAutorisation;

    private String libelleDemande;

    private Date dateDepot;

    private Long idTypeDemande;

    //private Long idSession;

    private Long idPromoteur;

    private Long idEtablissement;


}

