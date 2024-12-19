package univ.gov.campusfaso.accreditations_service.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dto.NotificationDTO;
import univ.gov.campusfaso.accreditations_service.service.NotificationService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConfig.URI_PREFIX)
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;


    @GetMapping(EndpointConfig.NOTIFICATION)
    public ResponseEntity<List<NotificationDTO>> getAllNotifications() {
        List<NotificationDTO> ty = notificationService.findAll();
        return ResponseEntity.ok(ty);
    }

    @GetMapping(EndpointConfig.NOTIFICATION+"/{id}")
    public ResponseEntity<NotificationDTO> getNotificationById(@PathVariable Long id) {
        NotificationDTO notification = notificationService.findById(id);
        return ResponseEntity.ok(notification);
    }

    @PostMapping(EndpointConfig.NOTIFICATION)
    public ResponseEntity<NotificationDTO> createNotification(@RequestBody NotificationDTO notificationDTO) {
        NotificationDTO ty = notificationService.create(notificationDTO);
        return new ResponseEntity<>(ty, HttpStatus.CREATED);
    }

    @PutMapping(EndpointConfig.NOTIFICATION+"/{id}")
    public ResponseEntity<NotificationDTO> updateNotification(@PathVariable Long id, @RequestBody NotificationDTO notificationDTO) {
        NotificationDTO ty = notificationService.update(id, notificationDTO);
        return ResponseEntity.ok(ty);
    }

    @DeleteMapping(EndpointConfig.NOTIFICATION+"/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable Long id) {
        notificationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
