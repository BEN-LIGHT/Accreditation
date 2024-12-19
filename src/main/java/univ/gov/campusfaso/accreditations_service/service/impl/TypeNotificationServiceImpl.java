package univ.gov.campusfaso.accreditations_service.service.impl;

import com.github.dozermapper.core.Mapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import univ.gov.campusfaso.accreditations_service.dao.entity.TypeNotification;
import univ.gov.campusfaso.accreditations_service.dao.repository.TypeNotificationRepository;
import univ.gov.campusfaso.accreditations_service.dto.TypeNotificationDTO;
import univ.gov.campusfaso.accreditations_service.exception.ResourceNotFoundException;
import univ.gov.campusfaso.accreditations_service.service.TypeNotificationService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TypeNotificationServiceImpl implements TypeNotificationService {

    private final TypeNotificationRepository typeNotificationRepository;
    private final Mapper mapper;

    @Override
    public List<TypeNotificationDTO> findAll() {
        return typeNotificationRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public TypeNotificationDTO findById(Long id) {
        TypeNotification ty = typeNotificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Type notification not found with id: " + id));
        return mapToDTO(ty);
    }

    @Override
    public TypeNotificationDTO create(TypeNotificationDTO typeNotificationDTO) {
        TypeNotification typeNotification = mapper.map(typeNotificationDTO, TypeNotification.class);
        return mapToDTO(typeNotificationRepository.save(typeNotification));
    }

    @Override
    public TypeNotificationDTO update(Long id, TypeNotificationDTO typeNotificationDTO) {
        TypeNotification typeNotification = typeNotificationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("type notification not found with id: " + id));
        typeNotification.setLibelleTypeNotification(typeNotificationDTO.getLibelleTypeNotification());
        return mapToDTO(typeNotificationRepository.save(typeNotification));
    }

    @Override
    public void delete(Long id) {
        TypeNotification ty = typeNotificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("type notification not found with id: " + id));
        typeNotificationRepository.delete(ty);
    }

    private TypeNotificationDTO mapToDTO(TypeNotification typeNotification) {
        TypeNotificationDTO dto = new TypeNotificationDTO();
        dto.setIdTypeNotification(typeNotification.getIdTypeNotification());
        dto.setLibelleTypeNotification(typeNotification.getLibelleTypeNotification());
        return dto;
    }
}
