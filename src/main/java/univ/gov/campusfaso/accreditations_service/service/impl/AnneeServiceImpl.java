package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Annee;
import univ.gov.campusfaso.accreditations_service.dao.repository.AnneeRepository;
import univ.gov.campusfaso.accreditations_service.dto.AnneeDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.AnneeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnneeServiceImpl implements AnneeService {

    private final AnneeRepository anneeRepository;
    @Override
    public List<AnneeDTO> findAll() {
        return anneeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public AnneeDTO findById(Long id) {
        Annee annee = anneeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Annee not found with id: " + id));
        return mapToDTO(annee);
    }

    @Override
    public AnneeDTO create(AnneeDTO createAnneeDTO) {
        Annee annee = new Annee();
        annee.setLibelleAnnee(createAnneeDTO.getLibelleAnnee());
        return mapToDTO(anneeRepository.save(annee));
    }

    @Override
    public AnneeDTO update(Long id, AnneeDTO updateAnneeDTO) {
        Annee annee = anneeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Annee not found with id: " + id));
        annee.setLibelleAnnee(updateAnneeDTO.getLibelleAnnee());
        return mapToDTO(anneeRepository.save(annee));
    }

    @Override
    public void delete(Long id) {
        Annee annee = anneeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Annee not found with id: " + id));
        anneeRepository.delete(annee);
    }

    private AnneeDTO mapToDTO(Annee annee) {
        AnneeDTO dto = new AnneeDTO();
        dto.setIdAnnee(annee.getIdAnnee());
        dto.setLibelleAnnee(annee.getLibelleAnnee());
        return dto;
    }
}
