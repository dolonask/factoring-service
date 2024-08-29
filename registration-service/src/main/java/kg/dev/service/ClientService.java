package kg.dev.service;

import kg.dev.entities.SalesPoint;
import kg.dev.entities.User;
import kg.dev.entities.UserMkkData;
import kg.dev.entities.UserPassportData;
import kg.dev.entities.enums.RoleName;
import kg.dev.entities.enums.UserMkkDataStatus;
import kg.dev.exceptions.ClientAlreadyExistsException;
import kg.dev.exceptions.EntityNotFoundException;
import kg.dev.mapper.ClientMkkDataMapper;
import kg.dev.mapper.SalesPointMapper;
import kg.dev.mapper.UserMapper;
import kg.dev.mapper.UserPassportDataMapper;
import kg.dev.model.*;
import kg.dev.repository.UserMkkDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final SalesPointService salesPointService;
    private UserService userService;
    private UserPassportDataService userPassportDataService;
    private final UserMkkDataRepository userMkkDataRepository;
    private final MkkService mkkService;


    public ResponseEntity<ClientDTO> save(ClientDTO clientDTO) {
        User user = userService.fetchOrCreate(clientDTO.getName(), null, clientDTO.getName(), clientDTO.getEmail(), RoleName.USER, clientDTO.getPin());
        Optional<UserPassportData> userPassportDataOptional = userPassportDataService.findByUserId(user.getId());

        if (userPassportDataOptional.isPresent()) {
            throw new ClientAlreadyExistsException(HttpStatus.CONFLICT.value(), "Клиент уже зарегистрирован в системе");
        }

        clientDTO.getUserPassportData().setUserId(user.getId());

        UserPassportData userPassportData = UserPassportDataMapper.toEntity(clientDTO.getUserPassportData());

        userPassportDataService.save(userPassportData);

        ClientDTO createdClient = UserMapper.toClientDTO(user);
        createdClient.setUserPassportData(UserPassportDataMapper.toDTO(userPassportData));

        return ResponseEntity.ok(createdClient);
    }

    public ResponseEntity<ClientMkkDTO> bindMkks(ClientMkkDTO clientMkkDTO) {
        Optional<User> userOptional = userService.findById(clientMkkDTO.getClientId());
        if (userOptional.isEmpty()){
            throw new EntityNotFoundException(HttpStatus.NOT_FOUND.value(), "Клиент не найден");
        }
        User user = userOptional.get();

        List<ClientMkkDataDTO> mkks = clientMkkDTO.getMkks();
        List<UserMkkData> userMkkDatas = new ArrayList<>();
        mkks.forEach(mkkData -> {
            UserMkkData entity = ClientMkkDataMapper.toEntity(mkkData, user.getId());
            entity.setActualStatus(UserMkkDataStatus.ACTIVE);
            entity.setMkk(mkkService.findById(entity.getMkkId()));
            userMkkDatas.add(entity);
        });

        userMkkDataRepository.saveAll(userMkkDatas);

        List<ClientMkkDataDTO> createdOnes = userMkkDatas.stream().map(ClientMkkDataMapper::toDto).collect(Collectors.toList());

        clientMkkDTO.setMkks(createdOnes);


        return ResponseEntity.ok(clientMkkDTO);
    }

    public ResponseEntity<ClientSalesPointDTO> bindSalesPoints(ClientSalesPointDTO clientSalesPointDTO) {
        Optional<User> userOptional = userService.findById(clientSalesPointDTO.getClientId());
        if (userOptional.isEmpty()){
            throw new EntityNotFoundException(HttpStatus.NOT_FOUND.value(), "Клиент не найден");
        }

        User user = userOptional.get();

        List<SalesPointDTO> salesPointDTOS = clientSalesPointDTO.getSalesPoints();

        List<SalesPoint> salesPoints = new ArrayList<>();

        salesPointDTOS.forEach(salesPointDTO ->{
            SalesPoint entity = SalesPointMapper.toEntity(salesPointDTO, user);
            salesPoints.add(entity);
        });

        salesPointService.saveAll(salesPoints);

        List<SalesPointDTO> createdSalesPoints = salesPoints.stream().map(SalesPointMapper::toDto).collect(Collectors.toList());

        clientSalesPointDTO.setSalesPoints(salesPointDTOS);

        return ResponseEntity.ok(clientSalesPointDTO);
    }
}
