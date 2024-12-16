package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dto.PieceJointeDTO;
import univ.gov.campusfaso.accreditations_service.service.PieceJointeService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class PieceJointeServiceImpl implements PieceJointeService {
    @Override
    public List<PieceJointeDTO> findAll() {
        return null;
    }

    @Override
    public PieceJointeDTO findById(Long id) {
        return null;
    }

    @Override
    public PieceJointeDTO create(PieceJointeDTO PieceJointeDTO) {
        return null;
    }

    @Override
    public PieceJointeDTO update(Long id, PieceJointeDTO updatePieceJointeDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
