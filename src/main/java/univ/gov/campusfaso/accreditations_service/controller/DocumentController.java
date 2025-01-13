package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.DocumentDTO;
import univ.gov.campusfaso.accreditations_service.exception.DtoNullException;
import univ.gov.campusfaso.accreditations_service.exception.FileNotSupportedException;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.DocumentService;

import java.io.File;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX + EndpointConfig.DOCUMENT)
@Slf4j
public class DocumentController {
	
	private final DocumentService documentService;
	
	@GetMapping()
	public ResponseEntity<List<DocumentDTO>> getAllDocument() {
		List<DocumentDTO> documentDTOS = documentService.findAll();
		return ResponseEntity.ok(documentDTOS);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<DocumentDTO> getDocumentById(@PathVariable Long id) throws ResourceNotFoundException, DtoNullException {
		DocumentDTO documentDTO = documentService.findById(id);
		return ResponseEntity.ok(documentDTO);
	}
	
	@PostMapping()
	public ResponseEntity<DocumentDTO> createDocument(@RequestBody DocumentDTO createDocumentDTO) throws ResourceNotFoundException, DtoNullException, FileNotSupportedException {
		DocumentDTO documentDTO = documentService.create(createDocumentDTO);
		return new ResponseEntity<>(documentDTO, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<DocumentDTO> updateDocument(@PathVariable Long id, @RequestBody DocumentDTO updateDocumentDTO) throws ResourceNotFoundException, DtoNullException, FileNotSupportedException {
		DocumentDTO documentDTO = documentService.update(id, updateDocumentDTO);
		return ResponseEntity.ok(documentDTO);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDocument(@PathVariable Long id) throws ResourceNotFoundException {
		documentService.delete(id);
		return ResponseEntity.noContent().build();
	}
}
