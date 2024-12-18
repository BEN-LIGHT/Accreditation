package univ.gov.campusfaso.accreditations_service.service;

import univ.gov.campusfaso.accreditations_service.dto.PieceJointeDTO;

import java.util.List;

public interface PieceJointeService {
    List<PieceJointeDTO> findAll();
    PieceJointeDTO findById(Long id);
    PieceJointeDTO create(PieceJointeDTO PieceJointeDTO);
    PieceJointeDTO update(Long id, PieceJointeDTO updatePieceJointeDTO);
    void delete(Long id);
}
