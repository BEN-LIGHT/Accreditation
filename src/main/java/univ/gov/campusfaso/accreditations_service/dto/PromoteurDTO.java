package univ.gov.campusfaso.accreditations_service.dto;

import jakarta.persistence.Column;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PromoteurDTO {
    private Long idPromoteur;
    private String nomPromoteur;
    private String prenomPromoteur;
    private String descriptionPromoteur;
    private String telephone;
    private String email;
    private String adresse;
    private String typePromoteur;
}
