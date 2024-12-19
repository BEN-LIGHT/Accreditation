package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDocument;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class DocumentDTO {
    private Long idDocument;

    private String nomDocument;

    private LocalDate dateDepot;

    private String lienDocument;

    private TypeDocument typeDocument;
}
