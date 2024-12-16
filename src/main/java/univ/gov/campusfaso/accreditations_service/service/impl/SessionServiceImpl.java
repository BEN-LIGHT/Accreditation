package univ.gov.campusfaso.accreditations_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dto.SessionDTO;
import univ.gov.campusfaso.accreditations_service.service.SessionService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class SessionServiceImpl implements SessionService {
    @Override
    public List<SessionDTO> findAll() {
        return null;
    }

    @Override
    public SessionDTO findById(Long id) {
        return null;
    }

    @Override
    public SessionDTO create(SessionDTO anneeDTO) {
        return null;
    }

    @Override
    public SessionDTO update(Long id, SessionDTO updateSessionDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
