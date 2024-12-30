package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.ResponsableEtablissementDTO;
import univ.gov.campusfaso.accreditations_service.service.ResponsableEtablissementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.RESPONSABLE_ETABLISSEMENT)
@Slf4j
public class ResponsableEtablissementController {
	
	private final ResponsableEtablissementService responsableEtablissementService;
	
	
	@GetMapping()
	public ResponseEntity<List<ResponsableEtablissementDTO>> getAllResponsableEtablissement() {
		List<ResponsableEtablissementDTO> responsableEtablissementDTOS = responsableEtablissementService.findAll();
		return ResponseEntity.ok(responsableEtablissementDTOS);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponsableEtablissementDTO> getResponsableEtablissementById(@PathVariable Long id) {
		ResponsableEtablissementDTO responsableEtablissementDTO = responsableEtablissementService.findById(id);
		return ResponseEntity.ok(responsableEtablissementDTO);
	}
	
	@PostMapping()
	public ResponseEntity<ResponsableEtablissementDTO> createResponsableEtablissement(@RequestBody ResponsableEtablissementDTO createTesponsableEtablissementDTO) {
		ResponsableEtablissementDTO responsableEtablissementDTO = responsableEtablissementService.create(createTesponsableEtablissementDTO);
		return new ResponseEntity<>(responsableEtablissementDTO, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponsableEtablissementDTO> updateResponsableEtablissement(@PathVariable Long id, @RequestBody ResponsableEtablissementDTO updateResponsableEtablissementDTO) {
		ResponsableEtablissementDTO responsableEtablissementDTO = responsableEtablissementService.update(id, updateResponsableEtablissementDTO);
		return ResponseEntity.ok(responsableEtablissementDTO);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteResponsableEtablissement(@PathVariable Long id) {
		responsableEtablissementService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
