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
public class PieceJointeDTO {
    private Long idPieceJointe;
    private String libellePieceJointe;
    private String cheminPieceJointe;
    private Long idCategoriePieceJointe;
    private Long idDemandeAccreditation;
    private Long idDossierSuivi;

}
