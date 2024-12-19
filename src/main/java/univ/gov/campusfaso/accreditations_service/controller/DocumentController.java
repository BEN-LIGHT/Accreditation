package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.DocumentDTO;
import univ.gov.campusfaso.accreditations_service.service.DocumentService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class DocumentController {

    private final DocumentService documentService;

    @GetMapping(EndpointConfig.DOCUMENT)
    public ResponseEntity<List<DocumentDTO>> getAllDocument() {
        List<DocumentDTO> ty = documentService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.DOCUMENT+"/{id}")
    public ResponseEntity<DocumentDTO> getDocumentById(@PathVariable Long id) {
        DocumentDTO document = documentService.findById(id);
        return ResponseEntity.ok(document);
    }

    @PostMapping(EndpointConfig.DOCUMENT)
    public ResponseEntity<DocumentDTO> createDocument(@RequestBody DocumentDTO documentDTO) {
        DocumentDTO ty = documentService.create(documentDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.DOCUMENT+"/{id}")
    public ResponseEntity<DocumentDTO> updateDocument(@PathVariable Long id, @RequestBody DocumentDTO documentDTO) {
        DocumentDTO ty = documentService.update(id, documentDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.DOCUMENT+"/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable Long id) {
        documentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
