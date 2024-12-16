package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dto.PromoteurDTO;
import univ.gov.campusfaso.accreditations_service.service.PromoteurService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class PromoteurServiceImpl implements PromoteurService {
    @Override
    public List<PromoteurDTO> findAll() {
        return null;
    }

    @Override
    public PromoteurDTO findById(Long id) {
        return null;
    }

    @Override
    public PromoteurDTO create(PromoteurDTO PromoteurDTO) {
        return null;
    }

    @Override
    public PromoteurDTO update(Long id, PromoteurDTO updatePromoteurDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
