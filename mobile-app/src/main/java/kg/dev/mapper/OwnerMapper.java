package kg.dev.mapper;

import kg.dev.entities.User;
import kg.dev.model.OwnerDTO;

public class OwnerMapper {
    public static OwnerDTO toDTO(User user) {
        if (user == null) {
            return null;
        }
        OwnerDTO dto = new OwnerDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setPhone(user.getPhone());
        dto.setPin(user.getPin());
        return dto;
    }

    public static User toEntity(OwnerDTO dto) {
        if (dto == null) {
            return null;
        }
        User user = new User();
        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        user.setPin(dto.getPin());
        return user;
    }
}
