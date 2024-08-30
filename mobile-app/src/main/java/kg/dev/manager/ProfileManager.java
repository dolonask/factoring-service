package kg.dev.manager;

import kg.dev.entities.Mkk;
import kg.dev.entities.User;
import kg.dev.entities.UserMkkData;
import kg.dev.model.BaseProfileDTO;
import kg.dev.model.ClientProfileDTO;
import kg.dev.model.UserMkkDTOLimits;
import kg.dev.service.MkkService;
import kg.dev.service.UserMkkDataService;
import kg.dev.service.UserService;
import kg.dev.utils.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProfileManager {

    private final UserMkkDataService userMkkDataService;
    private final MkkService mkkService;
    private final UserService userService;

    public ResponseEntity<ClientProfileDTO> getProfile() {
        Long currentUserId = AuthUtil.getCurrentUserId();
        User user = userService.findById(currentUserId);

        List<UserMkkData> allActiveByUserId = userMkkDataService.findAllActiveByUserId(currentUserId);
        List<Mkk> mkks = mkkService.fetchAllById(allActiveByUserId.stream().map(UserMkkData::getMkkId).collect(Collectors.toList()));
        Map<Long, String> mkkIdToNameMap = mkks.stream()
                .collect(Collectors.toMap(Mkk::getId, Mkk::getName));
        List<UserMkkDTOLimits> userMkkDTOLimits = mapToUserMkkDTOLimits(allActiveByUserId, mkkIdToNameMap);

        return ResponseEntity.ok(ClientProfileDTO.builder()
                .name(user.getName())
                .phone(user.getPhone())
                .creditLimits(userMkkDTOLimits)
                .build());
    }

    public List<UserMkkDTOLimits> mapToUserMkkDTOLimits(List<UserMkkData> userMkkDataList, Map<Long, String> mkkIdToNameMap) {


        return userMkkDataList.stream().map(data -> {
            UserMkkDTOLimits dto = new UserMkkDTOLimits();
            dto.setMkkId(data.getMkkId());
            dto.setName(mkkIdToNameMap.get(data.getMkkId()));
            dto.setLimit(data.getCreditAmountLimit());
            dto.setUsedLimit(data.getUsedAmount());
            return dto;
        }).collect(Collectors.toList());
    }

    public ResponseEntity<BaseProfileDTO> getBaseProfile() {
        Long currentUserId = AuthUtil.getCurrentUserId();
        User user = userService.findById(currentUserId);
        return ResponseEntity.ok(BaseProfileDTO.builder()
                .phone(user.getPhone())
                .name(user.getName())
                .build()
        );
    }
}
