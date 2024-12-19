package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Promoteur;
import univ.gov.campusfaso.accreditations_service.dao.repository.PromoteurRepository;
import univ.gov.campusfaso.accreditations_service.dto.PromoteurDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.PromoteurService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PromoteurServiceImpl implements PromoteurService {
    private final PromoteurRepository promoteurRepository;
    private final Mapper mapper;
    @Override
    public List<PromoteurDTO> findAll() {
        return promoteurRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

    }

    @Override
    public PromoteurDTO findById(Long id) {

        Promoteur promoteur = promoteurRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Promoteur not found with id:" +id));
        return mapToDTO(promoteur);
    }

    @Override
    public PromoteurDTO create(PromoteurDTO createPromoteurDTO) {
        Promoteur promoteur = mapper.map(createPromoteurDTO, Promoteur.class);

        promoteur = promoteurRepository.save(promoteur);

        return mapToDTO(promoteur);

    }

    @Override
    public PromoteurDTO update(Long id, PromoteurDTO updatePromoteurDTO) {
        if (!promoteurRepository.existsById(id)){
            throw new ResourceNotFoundException("Promoteur not found with id:" +id);
        }
        Promoteur promoteur = mapper.map(updatePromoteurDTO, Promoteur.class);
        return mapToDTO(promoteur);
    }

    @Override
    public void delete(Long id) {
        Promoteur p = promoteurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id: " + id));
        promoteurRepository.delete(p);
    }

    private PromoteurDTO mapToDTO(Promoteur promoteur){
        PromoteurDTO dto = new PromoteurDTO();
        if (promoteur != null){
            dto = mapper.map(promoteur, PromoteurDTO.class);
        }
        return dto;
    }
}
