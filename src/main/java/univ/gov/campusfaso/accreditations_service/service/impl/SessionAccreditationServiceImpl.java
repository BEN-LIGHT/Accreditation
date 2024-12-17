package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Annee;
import univ.gov.campusfaso.accreditations_service.dao.entity.SessionAccreditation;
import univ.gov.campusfaso.accreditations_service.dao.repository.AnneeRepository;
import univ.gov.campusfaso.accreditations_service.dao.repository.SessionAccreditationRepository;
import univ.gov.campusfaso.accreditations_service.dto.SessionAccreditationDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.SessionAccreditationService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SessionAccreditationServiceImpl implements SessionAccreditationService {
    private final SessionAccreditationRepository sessionAccreditationRepository;
    private final AnneeRepository anneeRepository;
    @Override
    public List<SessionAccreditationDTO> findAll() {
        return sessionAccreditationRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SessionAccreditationDTO findById(Long id) {
        SessionAccreditation sessionAccreditation = sessionAccreditationRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Session non trouvée with id:" +id));
        return mapToDTO(sessionAccreditation);
    }

    @Override
    public SessionAccreditationDTO create(SessionAccreditationDTO createSessionDTO) {
        Long idAnnee = createSessionDTO.getIdAnnee();
        Annee annee = anneeRepository.findById(idAnnee)
                .orElseThrow(()->new ResourceNotFoundException("Année non trouvée with id:"+idAnnee));

        SessionAccreditation sessionAccreditation = new SessionAccreditation();

        sessionAccreditation.setLibelleSession(createSessionDTO.getLibelleSession());
        sessionAccreditation.setDescriptionSession(createSessionDTO.getDescriptionSession());
        sessionAccreditation.setDateOuverture(createSessionDTO.getDateOuverture());
        sessionAccreditation.setDateFermeture(createSessionDTO.getDateFermeture());
        sessionAccreditation.setAnnee(annee);
        sessionAccreditation = sessionAccreditationRepository.save(sessionAccreditation);

        return mapToDTO(sessionAccreditation);
    }

    @Override
    public SessionAccreditationDTO update(Long id, SessionAccreditationDTO updateSession) {

        Long idAnnee = updateSession.getIdAnnee();
        Annee annee = anneeRepository.findById(idAnnee)
                .orElseThrow(()->new ResourceNotFoundException("Année non trouvée with id:"+idAnnee));

        SessionAccreditation sessionAccreditation = sessionAccreditationRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Session non trouvée with id:" +id));

        sessionAccreditation.setLibelleSession(updateSession.getLibelleSession());
        sessionAccreditation.setDescriptionSession(updateSession.getDescriptionSession());
        sessionAccreditation.setDateOuverture(updateSession.getDateOuverture());
        sessionAccreditation.setDateFermeture(updateSession.getDateFermeture());
        sessionAccreditation.setAnnee(annee);
        sessionAccreditation = sessionAccreditationRepository.save(sessionAccreditation);

        return mapToDTO(sessionAccreditation);
    }

    @Override
    public void delete(Long id) {

    }

    private SessionAccreditationDTO mapToDTO(SessionAccreditation sessionAccreditation){
        SessionAccreditationDTO dto = new SessionAccreditationDTO();

        dto.setIdSession(sessionAccreditation.getIdSession());
        dto.setLibelleSession(sessionAccreditation.getLibelleSession());
        dto.setDescriptionSession(sessionAccreditation.getDescriptionSession());
        dto.setDateOuverture(sessionAccreditation.getDateOuverture());
        dto.setDateFermeture(sessionAccreditation.getDateFermeture());
        dto.setIdAnnee(sessionAccreditation.getAnnee().getIdAnnee());

        return dto;
    }
}
