package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.CategoriePieceJointe;
import univ.gov.campusfaso.accreditations_service.dao.repository.CategoriePieceJointeRepository;
import univ.gov.campusfaso.accreditations_service.dto.CategoriePieceJointeDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.CategoriePieceJointeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoriePieceJointeServiceImpl implements CategoriePieceJointeService {
    private final CategoriePieceJointeRepository categoriePieceJointeRepository;

    @Override
    public List<CategoriePieceJointeDTO> findAll() {

        return categoriePieceJointeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoriePieceJointeDTO findById(Long id) {
         CategoriePieceJointe categoriePieceJointe = categoriePieceJointeRepository.findById(id)
                 .orElseThrow(()-> new ResourceNotFoundException("Categorie non trouvéé" + id));
         return mapToDTO(categoriePieceJointe);
    }

    @Override
    public CategoriePieceJointeDTO create(CategoriePieceJointeDTO categoriePieceJointeDTO) {

        CategoriePieceJointe categoriePieceJointe = new CategoriePieceJointe();
        categoriePieceJointe.setLibelleCategorie(categoriePieceJointeDTO.getLibelleCategorie());
        return mapToDTO(categoriePieceJointeRepository.save(categoriePieceJointe));
    }

    @Override
    public CategoriePieceJointeDTO update(Long id, CategoriePieceJointeDTO updateCategoriePieceJointeDTO) {
        CategoriePieceJointe categoriePieceJointe = categoriePieceJointeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Annee not found with id: " + id));
        categoriePieceJointe.setLibelleCategorie(updateCategoriePieceJointeDTO.getLibelleCategorie());
        return mapToDTO(categoriePieceJointeRepository.save(categoriePieceJointe));
    }

    @Override
    public void delete(Long id) {
        CategoriePieceJointe categoriePieceJointe = categoriePieceJointeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Annee not found with id: " + id));
        categoriePieceJointeRepository.delete(categoriePieceJointe);

    }

    private CategoriePieceJointeDTO mapToDTO(CategoriePieceJointe categoriePieceJointe) {
        CategoriePieceJointeDTO dto = new CategoriePieceJointeDTO();
        dto.setIdCategorie(categoriePieceJointe.getIdCategorie());
        dto.setLibelleCategorie(categoriePieceJointe.getLibelleCategorie());
        return dto;
    }
}
