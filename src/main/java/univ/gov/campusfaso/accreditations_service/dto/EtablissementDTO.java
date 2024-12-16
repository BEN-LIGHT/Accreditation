package univ.gov.campusfaso.accreditations_service.dto;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EtablissementDTO {
    private Long idEtablissement;
    private String libelleEtablissement;
    private String descriptionEtablissement;
    private Long idPromoteur;

}
