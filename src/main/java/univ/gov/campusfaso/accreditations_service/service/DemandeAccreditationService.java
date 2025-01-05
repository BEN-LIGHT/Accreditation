package univ.gov.campusfaso.accreditations_service.service;


import univ.gov.campusfaso.accreditations_service.dto.CreateDemandeDTO;
import univ.gov.campusfaso.accreditations_service.dto.DemandeAccreditationDTO;

import java.util.List;

public interface DemandeAccreditationService {
	List<DemandeAccreditationDTO> findAll();
	
	DemandeAccreditationDTO findById(Long id);
	
	DemandeAccreditationDTO createSimple(DemandeAccreditationDTO DemandeAccreditationDTO);
	
	DemandeAccreditationDTO update(Long id, DemandeAccreditationDTO updateDemandeAccreditationDTO);
	
	String createDemandeAccreditation(CreateDemandeDTO createDemandeDTO);
	
	void delete(Long id);
}
