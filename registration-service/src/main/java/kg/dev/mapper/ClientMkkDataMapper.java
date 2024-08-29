package kg.dev.mapper;

import kg.dev.entities.UserMkkData;
import kg.dev.model.ClientMkkDataDTO;
import kg.dev.model.ContractDTO;
import kg.dev.model.CreditInfoDTO;
import kg.dev.model.MkkDto;

public class ClientMkkDataMapper {

    public static UserMkkData toEntity(ClientMkkDataDTO clientMkkDataDTO, Long clientId) {
        if (clientMkkDataDTO == null) {
            return null;
        }

        UserMkkData userMkkData = new UserMkkData();

        if (clientMkkDataDTO.getMkk() != null) {
            userMkkData.setMkkId(clientMkkDataDTO.getMkk().getId());
        }

        if (clientMkkDataDTO.getContract() != null) {
            ContractDTO contractDTO = clientMkkDataDTO.getContract();
            userMkkData.setContractNumber(contractDTO.getContractNumber());
            userMkkData.setSecretWord(contractDTO.getSecretWord());
            userMkkData.setContractStartTime(contractDTO.getContractStartTime());
            userMkkData.setContractEndTime(contractDTO.getContractEndTime());

            userMkkData.setAgreementFile(FileDataMapper.toEntity(clientMkkDataDTO.getMkk().getAgreementFile()));
        }


        if (clientMkkDataDTO.getCreditInfo() != null) {
            CreditInfoDTO creditInfoDTO = clientMkkDataDTO.getCreditInfo();
            userMkkData.setCreditAmountLimit(creditInfoDTO.getAmount());
            userMkkData.setMaxPeriod(creditInfoDTO.getMaxPeriod());
            userMkkData.setMinPeriod(creditInfoDTO.getMinPeriod());
            userMkkData.setPercentage(creditInfoDTO.getPercentage());
        }

        userMkkData.setUserId(clientId);

        return userMkkData;
    }

    public static ClientMkkDataDTO toDto(UserMkkData userMkkData) {
        if (userMkkData == null) {
            return null;
        }

        return ClientMkkDataDTO.builder()
                .mkk(toMkkDto(userMkkData))
                .contract(toContractDto(userMkkData))
                .creditInfo(toCreditInfoDto(userMkkData))
                .build();
    }

    private static MkkDto toMkkDto(UserMkkData userMkkData) {
        if (userMkkData == null || userMkkData.getMkkId() == null) {
            return null;
        }

        MkkDto mkkDto = new MkkDto();
        mkkDto.setId(userMkkData.getMkkId());
        mkkDto.setName(userMkkData.getMkk().getName());
        return mkkDto;
    }

    private static ContractDTO toContractDto(UserMkkData userMkkData) {
        if (userMkkData == null) {
            return null;
        }

        return ContractDTO.builder()
                .contractNumber(userMkkData.getContractNumber())
                .secretWord(userMkkData.getSecretWord())
                .contractStartTime(userMkkData.getContractStartTime())
                .contractEndTime(userMkkData.getContractEndTime())
                .contractFile(FileDataMapper.toDto(userMkkData.getAgreementFile()))
                .build();
    }

    private static CreditInfoDTO toCreditInfoDto(UserMkkData userMkkData) {
        if (userMkkData == null) {
            return null;
        }

        return CreditInfoDTO.builder()
                .amount(userMkkData.getCreditAmountLimit())
                .maxPeriod(userMkkData.getMaxPeriod())
                .minPeriod(userMkkData.getMinPeriod())
                .percentage(userMkkData.getPercentage())
                .build();
    }
}
