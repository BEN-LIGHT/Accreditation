package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.DossierSuiviDTO;
import univ.gov.campusfaso.accreditations_service.service.DossierSuiviService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.DOSSIER_SUIVI)
@Slf4j
public class DossierSuiviController {
	private final DossierSuiviService dossierSuiviService;
	
	@GetMapping()
	public ResponseEntity<List<DossierSuiviDTO>> getAllDossierSuivis() {
		List<DossierSuiviDTO> dossierSuiviDTOS = dossierSuiviService.findAll();
		return ResponseEntity.ok(dossierSuiviDTOS);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<DossierSuiviDTO> getDossierSuiviById(@PathVariable Long id) {
		DossierSuiviDTO dossierSuiviDTO = dossierSuiviService.findById(id);
		return ResponseEntity.ok(dossierSuiviDTO);
	}
	
	@PostMapping()
	public ResponseEntity<DossierSuiviDTO> createDossierSuivi(@RequestBody DossierSuiviDTO createDossierSuiviDTO) {
		DossierSuiviDTO dossierSuiviDTO = dossierSuiviService.create(createDossierSuiviDTO);
		return new ResponseEntity<>(dossierSuiviDTO, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<DossierSuiviDTO> updateDossierSuivi(@PathVariable Long id, @RequestBody DossierSuiviDTO updateDossierSuiviDTO) {
		DossierSuiviDTO dossierSuiviDTO = dossierSuiviService.update(id, updateDossierSuiviDTO);
		return ResponseEntity.ok(dossierSuiviDTO);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDossierSuivi(@PathVariable Long id) {
		dossierSuiviService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
