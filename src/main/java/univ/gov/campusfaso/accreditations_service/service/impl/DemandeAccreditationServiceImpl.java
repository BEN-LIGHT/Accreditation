package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.*;
import univ.gov.campusfaso.accreditations_service.dao.repository.*;
import univ.gov.campusfaso.accreditations_service.dto.DemandeAccreditationDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DemandeAccreditationService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DemandeAccreditationServiceImpl implements DemandeAccreditationService {
    private final DemandeAccreditationRepository demandeAccreditationRepository;
    private final TypeDemandeRepository typeDemandeRepository;
    private final PromoteurRepository promoteurRepository;
    private final Mapper mapper;
    private final EtablissementRepository etablissementRepository;

    @Override
    public List<DemandeAccreditationDTO> findAll() {
        return demandeAccreditationRepository.findAll().
                stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DemandeAccreditationDTO findById(Long id) {
        DemandeAccreditation demandeAccreditation = demandeAccreditationRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Demande non trouvée" + id));
        return mapToDTO(demandeAccreditation);
    }

    @Override
    public DemandeAccreditationDTO create(DemandeAccreditationDTO createDemandeAccreditationDTO) {

        // cherche le typeDemande, la sessionAccreditation et le promoteur de la demande par leur id
        TypeDemande typeDemande = typeDemandeRepository.findById(createDemandeAccreditationDTO.getTypeDemande().getIdTypeDemande())
                .orElseThrow(() -> new ResourceNotFoundException("TypeDemande not found with id: " + createDemandeAccreditationDTO.getTypeDemande().getIdTypeDemande()));
        Promoteur promoteur = promoteurRepository.findById(createDemandeAccreditationDTO.getPromoteur().getIdPromoteur())
                .orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id" + createDemandeAccreditationDTO.getPromoteur().getIdPromoteur()));

        Etablissement etablissement = etablissementRepository.findById(createDemandeAccreditationDTO.getEtablissement().getIdEtablissement())
                .orElseThrow(() -> new ResourceNotFoundException("Etablissement not found with id" + createDemandeAccreditationDTO.getEtablissement().getIdEtablissement()));

        DemandeAccreditation demandeAccreditation = mapper.map(createDemandeAccreditationDTO, DemandeAccreditation.class);

        // set les champs propres à demandes

        demandeAccreditation.setPromoteur(promoteur);
        demandeAccreditation.setTypeDemande(typeDemande);
        demandeAccreditation.setEtablissement(etablissement);

        //return l'object saved et map en DTO
        return mapToDTO(demandeAccreditationRepository.save(demandeAccreditation));
    }

    @Override
    public DemandeAccreditationDTO update(Long id, DemandeAccreditationDTO updateDemandeAccreditationDTO) {
        DemandeAccreditation demandeAccreditation = demandeAccreditationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande not found with" + id));
        demandeAccreditation.setLibelleDemande(updateDemandeAccreditationDTO.getLibelleDemande());
        return mapToDTO(demandeAccreditationRepository.save(demandeAccreditation));
    }

    @Override
    public void delete(Long id) {
        DemandeAccreditation d = demandeAccreditationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande accreditation not found with id: " + id));
        demandeAccreditationRepository.delete(d);
    }

    private DemandeAccreditationDTO mapToDTO(DemandeAccreditation demandeAccreditation) {
        DemandeAccreditationDTO dto = new DemandeAccreditationDTO();
        if (demandeAccreditation != null) {
            dto = mapper.map(demandeAccreditation, DemandeAccreditationDTO.class);
        }
        return dto;
    }
}
