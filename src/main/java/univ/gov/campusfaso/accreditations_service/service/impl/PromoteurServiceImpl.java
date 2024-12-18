package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Promoteur;
import univ.gov.campusfaso.accreditations_service.dao.entity.enums.ETypePromoteur;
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
        Promoteur promoteur = new Promoteur();

        promoteur.setNomPromoteur(createPromoteurDTO.getNomPromoteur());
        promoteur.setPrenomPromoteur(createPromoteurDTO.getPrenomPromoteur());
        promoteur.setEmail(createPromoteurDTO.getEmail());
        promoteur.setDescriptionPromoteur(createPromoteurDTO.getDescriptionPromoteur());
        promoteur.setTypePromoteur(ETypePromoteur.valueOf(createPromoteurDTO.getTypePromoteur()));
        promoteur.setAdresse(createPromoteurDTO.getAdresse());
        promoteur.setTelephone(createPromoteurDTO.getTelephone());
        promoteur = promoteurRepository.save(promoteur);

        return mapToDTO(promoteur);

    }

    @Override
    public PromoteurDTO update(Long id, PromoteurDTO updatePromoteurDTO) {
        Promoteur promoteur = promoteurRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Promoteur not found with id:" +id));
        promoteur.setNomPromoteur(updatePromoteurDTO.getNomPromoteur());
        promoteur.setPrenomPromoteur(updatePromoteurDTO.getPrenomPromoteur());
        promoteur.setEmail(updatePromoteurDTO.getEmail());
        promoteur.setDescriptionPromoteur(updatePromoteurDTO.getDescriptionPromoteur());
        promoteur.setTypePromoteur(ETypePromoteur.valueOf(updatePromoteurDTO.getTypePromoteur()));
        promoteur.setAdresse(updatePromoteurDTO.getAdresse());
        promoteur.setTelephone(updatePromoteurDTO.getTelephone());

        return mapToDTO(promoteur);
    }

    @Override
    public void delete(Long id) {

    }

    private PromoteurDTO mapToDTO(Promoteur promoteur){
        PromoteurDTO dto = new PromoteurDTO();

        dto.setIdPromoteur(promoteur.getIdPromoteur());
        dto.setNomPromoteur(promoteur.getNomPromoteur());
        dto.setPrenomPromoteur(promoteur.getPrenomPromoteur());
        dto.setDescriptionPromoteur(promoteur.getDescriptionPromoteur());
        dto.setEmail(promoteur.getEmail());
        dto.setTelephone(promoteur.getTelephone());
        dto.setAdresse(promoteur.getAdresse());
        dto.setTypePromoteur(String.valueOf(promoteur.getTypePromoteur()));

        return dto;
    }
}
