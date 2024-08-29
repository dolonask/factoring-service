package kg.dev.mapper;

import kg.dev.entities.User;
import kg.dev.model.ClientDTO;

public class UserMapper {
    public static ClientDTO toClientDTO(User user) {
        if (user == null) {
            return null;
        }

        ClientDTO clientDTO = new ClientDTO();
        clientDTO.setId(user.getId());
        clientDTO.setName(user.getName());
        clientDTO.setEmail(user.getEmail());
        clientDTO.setPhone(user.getPhone());
        clientDTO.setPin(user.getPin());

        return clientDTO;
    }
}
