package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.AnneeDTO;
import univ.gov.campusfaso.accreditations_service.dto.TypeDocumentDTO;
import univ.gov.campusfaso.accreditations_service.service.AnneeService;
import univ.gov.campusfaso.accreditations_service.service.TypeDocumentService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class TypeDocumentController {

    private final TypeDocumentService typeDocumentService;


    @GetMapping(EndpointConfig.TYPE_DOCUMENT)
    public ResponseEntity<List<TypeDocumentDTO>> getAllTypeDocument() {
        List<TypeDocumentDTO> ty = typeDocumentService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.TYPE_DOCUMENT+"/{id}")
    public ResponseEntity<TypeDocumentDTO> getTypeDocumentById(@PathVariable Long id) {
        TypeDocumentDTO typeDocument = typeDocumentService.findById(id);
        return ResponseEntity.ok(typeDocument);
    }

    @PostMapping(EndpointConfig.TYPE_DOCUMENT)
    public ResponseEntity<TypeDocumentDTO> createAnnee(@RequestBody TypeDocumentDTO typeDocumentDTO) {
        TypeDocumentDTO ty = typeDocumentService.create(typeDocumentDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.TYPE_DOCUMENT+"/{id}")
    public ResponseEntity<TypeDocumentDTO> updateTypeDocument(@PathVariable Long id, @RequestBody TypeDocumentDTO typeDocumentDTO) {
        TypeDocumentDTO ty = typeDocumentService.update(id, typeDocumentDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.TYPE_DOCUMENT+"/{id}")
    public ResponseEntity<Void> deleteTypeDocument(@PathVariable Long id) {
        typeDocumentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
