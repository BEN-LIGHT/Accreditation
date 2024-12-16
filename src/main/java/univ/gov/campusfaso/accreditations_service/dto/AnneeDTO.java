package univ.gov.campusfaso.accreditations_service.dto;

import jakarta.persistence.Column;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AnneeDTO {

    private Long idAnnee;
    private String libelleAnnee;

}
