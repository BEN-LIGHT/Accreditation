package univ.gov.campusfaso.accreditations_service.service.impl;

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
    private final SessionRepository sessionRepository;
    private final PromoteurRepository promoteurRepository;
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
                orElseThrow(()-> new ResourceNotFoundException("Demande non trouvée" + id));
        return mapToDTO(demandeAccreditation);
    }

    @Override
    public DemandeAccreditationDTO create(DemandeAccreditationDTO createDemandeAccreditationDTO) {

        // cherche le typeDemande, la session et le promoteur de la demande par leur id
        TypeDemande typeDemande = typeDemandeRepository.findById(createDemandeAccreditationDTO.getIdTypeDemande())
                .orElseThrow(() -> new ResourceNotFoundException("TypeDemande not found with id: " + createDemandeAccreditationDTO.getIdTypeDemande()));
        Session session = sessionRepository.findById(createDemandeAccreditationDTO.getIdSession()).
                orElseThrow(()-> new ResourceNotFoundException("Session not found with id" + createDemandeAccreditationDTO.getIdSession()));
        Promoteur promoteur = promoteurRepository.findById(createDemandeAccreditationDTO.getIdPromoteur())
                .orElseThrow(() -> new ResourceNotFoundException("Promoteur not found with id" + createDemandeAccreditationDTO.getIdPromoteur()));

        Etablissement etablissement = etablissementRepository.findById(createDemandeAccreditationDTO.getIdEtablissement())
                .orElseThrow(()->new ResourceNotFoundException("Etablissement not found with id" +createDemandeAccreditationDTO.getIdEtablissement()));

        DemandeAccreditation demandeAccreditation = new DemandeAccreditation();

        // set les champs propres à demandes
        demandeAccreditation.setIdDemandeAutorisation(createDemandeAccreditationDTO.getIdDemandeAutorisation());
        demandeAccreditation.setLibelleDemande(createDemandeAccreditationDTO.getLibelleDemande());
        demandeAccreditation.setDateDepot(createDemandeAccreditationDTO.getDateDepot());

        // set le typeDemande
        demandeAccreditation.setTypeDemande(typeDemande);

        // set le typeDemande
        demandeAccreditation.setSession(session);

        // set le promoteur
        demandeAccreditation.setPromoteur(promoteur);
        //return l'object saved et map en DTO
        return mapToDTO(demandeAccreditationRepository.save(demandeAccreditation));
    }

    @Override
    public DemandeAccreditationDTO update(Long id, DemandeAccreditationDTO updateDemandeAccreditationDTO) {
       DemandeAccreditation demandeAccreditation = demandeAccreditationRepository.findById(id)
               .orElseThrow(()-> new ResourceNotFoundException("Demande not found with" + id));
       demandeAccreditation.setLibelleDemande(updateDemandeAccreditationDTO.getLibelleDemande());
       return mapToDTO(demandeAccreditationRepository.save(demandeAccreditation));
    }

    @Override
    public void delete(Long id) {

    }

    private DemandeAccreditationDTO mapToDTO(DemandeAccreditation demandeAccreditation){
        DemandeAccreditationDTO dto = new DemandeAccreditationDTO();

        dto.setIdDemandeAutorisation(demandeAccreditation.getIdDemandeAutorisation());
        dto.setLibelleDemande(demandeAccreditation.getLibelleDemande());
        dto.setDateDepot(demandeAccreditation.getDateDepot());
        dto.setIdSession(demandeAccreditation.getSession().getIdSession());
        dto.setIdPromoteur(demandeAccreditation.getPromoteur().getIdPromoteur());
        dto.setIdEtablissement(demandeAccreditation.getEtablissement().getIdEtablissement());
        dto.setIdTypeDemande(demandeAccreditation.getTypeDemande().getIdTypeDemande());
        return dto;
    }
}
