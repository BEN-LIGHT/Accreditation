package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dto.EtablissementDTO;
import univ.gov.campusfaso.accreditations_service.service.EtablissementService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EtablissementServiceImpl implements EtablissementService {
    @Override
    public List<EtablissementDTO> findAll() {
        return null;
    }

    @Override
    public EtablissementDTO findById(Long id) {
        return null;
    }

    @Override
    public EtablissementDTO create(EtablissementDTO EtablissementDTO) {
        return null;
    }

    @Override
    public EtablissementDTO update(Long id, EtablissementDTO updateEtablissementDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
