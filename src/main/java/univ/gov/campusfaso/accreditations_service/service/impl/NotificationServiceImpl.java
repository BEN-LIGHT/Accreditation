package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.Notification;
import univ.gov.campusfaso.accreditations_service.dao.repository.NotificationRepository;
import univ.gov.campusfaso.accreditations_service.dto.NotificationDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.NotificationService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final Mapper mapper;

    @Override
    public List<NotificationDTO> findAll() {
        return notificationRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public NotificationDTO findById(Long id) {
        Notification ty = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with id: " + id));
        return mapToDTO(ty);
    }

    @Override
    public NotificationDTO create(NotificationDTO notificationDTO) {
        Notification notification = mapper.map(notificationDTO, Notification.class);
        return mapToDTO(notificationRepository.save(notification));
    }

    @Override
    public NotificationDTO update(Long id, NotificationDTO notificationDTO) {
        if (!notificationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Notification not found with id: " + id);
        }
        Notification notification = mapper.map(notificationDTO, Notification.class);
        return mapToDTO(notificationRepository.save(notification));

    }

    @Override
    public void delete(Long id) {
        Notification ty = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with id: " + id));
        notificationRepository.delete(ty);
    }

    private NotificationDTO mapToDTO(Notification notification) {
        NotificationDTO dto = new NotificationDTO();
        dto.setIdNotification(notification.getIdNotification());
        dto.setDateEnvoi(notification.getDateEnvoi());
        dto.setMessage(notification.getMessage());
        dto.setTypeNotification(notification.getTypeNotification());
        return dto;
    }
}
