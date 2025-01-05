package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.CreateDemandeDTO;
import univ.gov.campusfaso.accreditations_service.dto.DemandeAccreditationDTO;
import univ.gov.campusfaso.accreditations_service.service.DemandeAccreditationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.DEMANDE_ACCREDITATION)
@Slf4j
public class DemandeAccredidationController {
	
	private final DemandeAccreditationService demandeAccreditationService;
	
	@GetMapping()
	public ResponseEntity<List<DemandeAccreditationDTO>> getAllDemandeAccreditations() {
		List<DemandeAccreditationDTO> demandeAccreditationDTOS = demandeAccreditationService.findAll();
		return ResponseEntity.ok(demandeAccreditationDTOS);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<DemandeAccreditationDTO> getDemandeAccreditationById(@PathVariable Long id) {
		DemandeAccreditationDTO demandeAccreditationDTO = demandeAccreditationService.findById(id);
		return ResponseEntity.ok(demandeAccreditationDTO);
	}
	
	@PostMapping("")
	public ResponseEntity<String> createDemandeAccreditation(@RequestBody CreateDemandeDTO createDemandeAccreditationDTO) {
		String creationOk = demandeAccreditationService.createDemandeAccreditation(createDemandeAccreditationDTO);
		return new ResponseEntity<>(creationOk, HttpStatus.CREATED);
	}
	
	@PostMapping("/simpleCreation")
	public ResponseEntity<DemandeAccreditationDTO> createDemandeAccreditationSimple(@RequestBody DemandeAccreditationDTO createDemandeAccreditationDTO) {
		DemandeAccreditationDTO demandeAccreditationDTO = demandeAccreditationService.createSimple(createDemandeAccreditationDTO);
		return new ResponseEntity<>(demandeAccreditationDTO, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<DemandeAccreditationDTO> updateDemandeAccreditation(@PathVariable Long id, @RequestBody DemandeAccreditationDTO updateDemandeAccreditationDTO) {
		DemandeAccreditationDTO demandeAccreditationDTO = demandeAccreditationService.update(id, updateDemandeAccreditationDTO);
		return ResponseEntity.ok(demandeAccreditationDTO);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDemandeAccreditation(@PathVariable Long id) {
		demandeAccreditationService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
}
