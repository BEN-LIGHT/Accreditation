package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.TypeDemandeDTO;
import univ.gov.campusfaso.accreditations_service.service.TypeDemandeService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.TYPE_DEMANDE)
@Slf4j
public class TypeDemandeController {
	
	private final TypeDemandeService typeDemandeService;
	
	@GetMapping()
	public ResponseEntity<List<TypeDemandeDTO>> getAllTypeDemande() {
		List<TypeDemandeDTO> typeDemandeDTOS = typeDemandeService.findAll();
		return ResponseEntity.ok(typeDemandeDTOS);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TypeDemandeDTO> getTypeDemandeById(@PathVariable Long id) {
		TypeDemandeDTO typeDemandeDTO = typeDemandeService.findById(id);
		return ResponseEntity.ok(typeDemandeDTO);
	}
	
	@PostMapping()
	public ResponseEntity<TypeDemandeDTO> createTypeDemande(@RequestBody TypeDemandeDTO createTypeDemandeDTO) {
		TypeDemandeDTO typeDemandeDTO = typeDemandeService.create(createTypeDemandeDTO);
		return new ResponseEntity<>(typeDemandeDTO, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<TypeDemandeDTO> updateTypeDemande(@PathVariable Long id, @RequestBody TypeDemandeDTO updateTypeDemandeDTO) {
		TypeDemandeDTO typeDemandeDTO = typeDemandeService.update(id, updateTypeDemandeDTO);
		return ResponseEntity.ok(typeDemandeDTO);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTypeDemande(@PathVariable Long id) {
		typeDemandeService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
