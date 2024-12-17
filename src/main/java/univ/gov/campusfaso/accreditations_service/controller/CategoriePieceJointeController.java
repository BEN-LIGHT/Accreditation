package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.CategoriePieceJointeDTO;
import univ.gov.campusfaso.accreditations_service.service.CategoriePieceJointeService;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class CategoriePieceJointeController {
    private final CategoriePieceJointeService categoriePieceJointeService;

    @GetMapping(EndpointConfig.CATEGORIE_PIECE_JOINTE)
    public ResponseEntity<List<CategoriePieceJointeDTO>> getAllAnnees() {
        List<CategoriePieceJointeDTO> categories = categoriePieceJointeService.findAll();
        return ResponseEntity.ok(categories);
    }

    @GetMapping(EndpointConfig.CATEGORIE_PIECE_JOINTE+"/{id}")
    public ResponseEntity<CategoriePieceJointeDTO> getAnneeById(@PathVariable Long id) {
        CategoriePieceJointeDTO annee = categoriePieceJointeService.findById(id);
        return ResponseEntity.ok(annee);
    }

    @PostMapping(EndpointConfig.CATEGORIE_PIECE_JOINTE)
    public ResponseEntity<CategoriePieceJointeDTO> createAnnee(@RequestBody CategoriePieceJointeDTO
                                                                           createCategoriePieceJointeDTO)
    {
        CategoriePieceJointeDTO createdAnnee = categoriePieceJointeService.create(createCategoriePieceJointeDTO);
        return new ResponseEntity<>(createdAnnee, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.CATEGORIE_PIECE_JOINTE+"/{id}")
    public ResponseEntity<CategoriePieceJointeDTO> updateAnnee(@PathVariable Long id,
                                                               @RequestBody CategoriePieceJointeDTO updateAnneeDTO) {
        CategoriePieceJointeDTO updatedAnnee = categoriePieceJointeService.update(id, updateAnneeDTO);
        return ResponseEntity.ok(updatedAnnee);
    }

    @DeleteMapping(EndpointConfig.CATEGORIE_PIECE_JOINTE+"/{id}")
    public ResponseEntity<Void> deleteAnnee(@PathVariable Long id) {
        categoriePieceJointeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
