package kg.dev.mapper;

import kg.dev.entities.SalesPoint;
import kg.dev.entities.User;
import kg.dev.model.AddressDTO;
import kg.dev.model.ClientDTO;
import kg.dev.model.RegionDTO;
import kg.dev.model.SalesPointDTO;

public class SalesPointMapper {

    public static SalesPoint toEntity(SalesPointDTO dto, User owner) {
        if (dto == null) {
            return null;
        }

        SalesPoint salesPoint = new SalesPoint();
        salesPoint.setId(dto.getId());
        salesPoint.setName(dto.getName());

        salesPoint.setOwner(owner);

        AddressDTO address = dto.getAddress();
        if (address != null) {
            salesPoint.setLocation(address.getLocation());
            salesPoint.setStreet(address.getStreet());
        }

        salesPoint.setActive(true);
        salesPoint.setDeletedAt(null);


        return salesPoint;
    }

    public static SalesPointDTO toDto(SalesPoint salesPoint) {
        if (salesPoint == null) {
            return null;
        }

        SalesPointDTO salesPointDTO = new SalesPointDTO();
        salesPointDTO.setId(salesPoint.getId());
        salesPointDTO.setName(salesPoint.getName());

        // Setting the ClientDTO (assuming User entity has relevant fields)
        ClientDTO clientDTO = new ClientDTO();
        User owner = salesPoint.getOwner();
        if (owner != null) {
            clientDTO.setId(owner.getId());
            clientDTO.setName(owner.getName());
            clientDTO.setPhone(owner.getPhone());
            clientDTO.setPin(owner.getPin());
        }
        salesPointDTO.setClient(clientDTO);

        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setLocation(salesPoint.getLocation());
        addressDTO.setStreet(salesPoint.getStreet());

        RegionDTO regionDTO = new RegionDTO();
        regionDTO.setName(salesPoint.getLocation());
        addressDTO.setRegion(regionDTO);
        salesPointDTO.setAddress(addressDTO);

   /*     // Other specific fields like SpecDTO can be set similarly
        // Assuming SpecDTO is a simple DTO with no complex fields
        SpecDTO specDTO = new SpecDTO();
        salesPointDTO.setSpec(specDTO);*/

        return salesPointDTO;
    }
}
