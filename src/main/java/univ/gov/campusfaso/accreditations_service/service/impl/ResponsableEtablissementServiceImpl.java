package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.ResponsableEtablissement;
import univ.gov.campusfaso.accreditations_service.dao.repository.ResponsableEtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dto.ResponsableEtablissementDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.ResponsableEtablissementService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResponsableEtablissementServiceImpl implements ResponsableEtablissementService {

    private final ResponsableEtablissementRepository responsableEtablissementRepository;
    private final Mapper mapper;
    @Override
    public List<ResponsableEtablissementDTO> findAll() {
        return responsableEtablissementRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ResponsableEtablissementDTO findById(Long id) {
        ResponsableEtablissement resp = responsableEtablissementRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Responsable etablissement nont found with id:" +id));
        return mapToDTO(resp);
    }

    @Override
    public ResponsableEtablissementDTO create(ResponsableEtablissementDTO resp) {

        ResponsableEtablissement responsableEtablissement = mapper.map(resp, ResponsableEtablissement.class);
        return mapToDTO(responsableEtablissementRepository.save(responsableEtablissement));

    }

    @Override
    public ResponsableEtablissementDTO update(Long id, ResponsableEtablissementDTO resp) {
        if(!responsableEtablissementRepository.existsById(id)){
           throw new ResourceNotFoundException("Responsable etablissement nont found with id:" +id);
        }
        ResponsableEtablissement responsableEtablissement = mapper.map(resp, ResponsableEtablissement.class);
        return mapToDTO(responsableEtablissementRepository.save(responsableEtablissement));

    }

    @Override
    public void delete(Long id) {
        ResponsableEtablissement et = responsableEtablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Responsable etablissement not found with id: " + id));
        responsableEtablissementRepository.delete(et);
    }
    private ResponsableEtablissementDTO mapToDTO(ResponsableEtablissement responsableEtablissement) {
        ResponsableEtablissementDTO dto = new ResponsableEtablissementDTO();
        if (responsableEtablissement != null) {
         dto = mapper.map(responsableEtablissement, ResponsableEtablissementDTO.class);
        }
        return dto;
    }
}
