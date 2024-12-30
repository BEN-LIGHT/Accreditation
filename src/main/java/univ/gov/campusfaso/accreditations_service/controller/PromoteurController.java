package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.PromoteurDTO;
import univ.gov.campusfaso.accreditations_service.service.PromoteurService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.PROMOTEUR)
@Slf4j
public class PromoteurController {
	
	private final PromoteurService promoteurService;
	
	
	@GetMapping()
	public ResponseEntity<List<PromoteurDTO>> getAllPromoteurs() {
		List<PromoteurDTO> promoteurDTOS = promoteurService.findAll();
		return ResponseEntity.ok(promoteurDTOS);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PromoteurDTO> getPromoteurById(@PathVariable Long id) {
		PromoteurDTO promoteurDTO = promoteurService.findById(id);
		return ResponseEntity.ok(promoteurDTO);
	}
	
	@PostMapping()
	public ResponseEntity<PromoteurDTO> createPromateur(@RequestBody PromoteurDTO createPromoteurDTO) {
		PromoteurDTO promoteurDTO = promoteurService.create(createPromoteurDTO);
		return new ResponseEntity<>(promoteurDTO, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<PromoteurDTO> updatePromoteur(@PathVariable Long id, @RequestBody PromoteurDTO updatePromoteurDTO) {
		PromoteurDTO promoteurDTO = promoteurService.update(id, updatePromoteurDTO);
		return ResponseEntity.ok(promoteurDTO);
	}
	
	@DeleteMapping(EndpointConfig.PROMOTEUR + "/{id}")
	public ResponseEntity<Void> deletePromoteur(@PathVariable Long id) {
		promoteurService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
