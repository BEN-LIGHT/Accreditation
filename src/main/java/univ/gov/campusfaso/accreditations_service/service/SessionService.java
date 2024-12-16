package univ.gov.campusfaso.accreditations_service.service;

import univ.gov.campusfaso.accreditations_service.dto.SessionDTO;

import java.util.List;

public interface SessionService {
    List<SessionDTO> findAll();
    SessionDTO findById(Long id);
    SessionDTO create(SessionDTO anneeDTO);
    SessionDTO update(Long id, SessionDTO updateSessionDTO);
    void delete(Long id);
}
