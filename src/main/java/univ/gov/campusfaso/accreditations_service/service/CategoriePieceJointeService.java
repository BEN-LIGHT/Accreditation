package univ.gov.campusfaso.accreditations_service.service;

import univ.gov.campusfaso.accreditations_service.dto.CategoriePieceJointeDTO;

import java.util.List;

public interface CategoriePieceJointeService {
    List<CategoriePieceJointeDTO> findAll();
    CategoriePieceJointeDTO findById(Long id);
    CategoriePieceJointeDTO create(CategoriePieceJointeDTO CategoriePieceJointeDTO);
    CategoriePieceJointeDTO update(Long id, CategoriePieceJointeDTO updateCategoriePieceJointeDTO);
    void delete(Long id);
}
