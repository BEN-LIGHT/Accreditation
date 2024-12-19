package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeNotification;
import univ.gov.campusfaso.accreditations_service.dto.TypeDocumentDTO;
import univ.gov.campusfaso.accreditations_service.dto.TypeNotificationDTO;
import univ.gov.campusfaso.accreditations_service.service.TypeDocumentService;
import univ.gov.campusfaso.accreditations_service.service.TypeNotificationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class TypeNotificationController {

    private final TypeNotificationService typeNotificationService;


    @GetMapping(EndpointConfig.TYPE_NOTIFICATION)
    public ResponseEntity<List<TypeNotificationDTO>> getAllTypeNotifications() {
        List<TypeNotificationDTO> ty = typeNotificationService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.TYPE_NOTIFICATION+"/{id}")
    public ResponseEntity<TypeNotificationDTO> getTypeNotificationById(@PathVariable Long id) {
        TypeNotificationDTO typeNotification = typeNotificationService.findById(id);
        return ResponseEntity.ok(typeNotification);
    }

    @PostMapping(EndpointConfig.TYPE_NOTIFICATION)
    public ResponseEntity<TypeNotificationDTO> createNotification(@RequestBody TypeNotificationDTO typeNotificationDTO) {
        TypeNotificationDTO ty = typeNotificationService.create(typeNotificationDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.TYPE_NOTIFICATION+"/{id}")
    public ResponseEntity<TypeNotificationDTO> updateTypeNotification(@PathVariable Long id, @RequestBody TypeNotificationDTO typeNotificationDTO) {
        TypeNotificationDTO ty = typeNotificationService.update(id, typeNotificationDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.TYPE_NOTIFICATION+"/{id}")
    public ResponseEntity<Void> deleteTypeNotification(@PathVariable Long id) {
        typeNotificationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
