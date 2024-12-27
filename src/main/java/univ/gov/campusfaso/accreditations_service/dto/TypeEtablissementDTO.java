package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TypeEtablissementDTO {

    private Long IdTypeEtablissement;

    private String libelleTypeEtablissement;
}
