package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dto.TypeDemandeDTO;
import univ.gov.campusfaso.accreditations_service.service.TypeDemandeService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class TypeDemandeServiceImpl implements TypeDemandeService {
    @Override
    public List<TypeDemandeDTO> findAll() {
        return null;
    }

    @Override
    public TypeDemandeDTO findById(Long id) {
        return null;
    }

    @Override
    public TypeDemandeDTO create(TypeDemandeDTO TypeDemandeDTO) {
        return null;
    }

    @Override
    public TypeDemandeDTO update(Long id, TypeDemandeDTO updateTypeDemandeDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
