package univ.gov.campusfaso.accreditations_service.dto;

import lombok.*;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeDocument;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class DocumentDTO {
    private Long idDocument;

    private String nomDocument;

    private Instant dateDepot;

    private String dateDepotString;

    private String lienDocument;

    private TypeDocumentDTO typeDocument;

}
