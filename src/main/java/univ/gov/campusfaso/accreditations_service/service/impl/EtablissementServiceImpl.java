package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Etablissement;
import univ.gov.campusfaso.accreditations_service.dao.entity.Promoteur;
import univ.gov.campusfaso.accreditations_service.dao.repository.EtablissementRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.PromoteurRepository;
import univ.gov.campusfaso.accreditations_service.dto.EtablissementDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.EtablissementService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EtablissementServiceImpl implements EtablissementService {

    private final EtablissementRepository etablissementRepository;
    private final PromoteurRepository promoteurRepository;
    private final Mapper mapper;

    @Override
    public List<EtablissementDTO> findAll() {
        return etablissementRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

    }

    @Override
    public EtablissementDTO findById(Long id) {
        Etablissement etablissement = etablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Etablissement nont found with id:" + id));
        return mapToDTO(etablissement);

    }

    @Override
    public EtablissementDTO create(EtablissementDTO createEtablissementDTO) {
        Promoteur promoteur = promoteurRepository.findById(createEtablissementDTO.getPromoteur().getIdPromoteur())
                .orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id:" + createEtablissementDTO.getPromoteur().getIdPromoteur()));

        Etablissement etablissement = mapper.map(createEtablissementDTO, Etablissement.class);
        etablissement.setPromoteur(promoteur);
        return mapToDTO(etablissementRepository.save(etablissement));

    }

    @Override
    public EtablissementDTO update(Long id, EtablissementDTO updateEtablissementDTO) {
        if (!etablissementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Etablissement nont found with id:" + id);
        }
        Etablissement etablissement = mapper.map(updateEtablissementDTO, Etablissement.class);
        return mapToDTO(etablissement);

    }

    @Override
    public void delete(Long id) {
        Etablissement et = etablissementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Etablissement not found with id: " + id));
        etablissementRepository.delete(et);
    }

    private EtablissementDTO mapToDTO(Etablissement etablissement) {
        EtablissementDTO dto = new EtablissementDTO();
        if (etablissement != null) {
            dto = mapper.map(etablissement, EtablissementDTO.class);
        }
        return dto;
    }
}
