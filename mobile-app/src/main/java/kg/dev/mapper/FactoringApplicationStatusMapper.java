package kg.dev.mapper;

import kg.dev.entities.enums.FactoringApplicationStatus;

public class FactoringApplicationStatusMapper {


    /**
     * Ожидает действия
     * Отменена
     * Ожидает МКК
     * Одобрена МКК
     */
    public static String mapStatusForClient(FactoringApplicationStatus status) {
        switch (status) {
            case CREATED:
            case NEEDS_CONFIGURATION:
            case WAITING_FOR_CONFIRMATION_CLIENT:
                return FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_CLIENT.name();
            case WAITING_FOR_CONFIRMATION_MKK:
                return "WAITING_FOR_CONFIRMATION_MKK";
            case APPROVED:
                return FactoringApplicationStatus.APPROVED.name();
            case DUPLICATED:
                return FactoringApplicationStatus.CANCELLED.name();
            case CANCELLED:
            case REJECTED:
                return FactoringApplicationStatus.CANCELLED.name();
            case ON_HOLD:
                return FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_MKK.name();
            case COMPLETED:
                return FactoringApplicationStatus.APPROVED.name();
            case IN_PROGRESS:
                return FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_MKK.name();
            case PROCESSING:
                return FactoringApplicationStatus.WAITING_FOR_CONFIRMATION_MKK.name();
            default:
                return FactoringApplicationStatus.CANCELLED.name();
        }
    }

    /**
     * Создана - данный статус будет до того момента, пока клиент не отклонит заявку или пока его не одобрит МКК
     * Отклонена - если клинет отклонил заявку
     * Подтверждена - если МКК одобрил заявку
     */
    public static String mapStatusForSupplier(FactoringApplicationStatus status) {
        switch (status) {
            case CREATED:
            case NEEDS_CONFIGURATION:
            case WAITING_FOR_CONFIRMATION_CLIENT:
            case WAITING_FOR_CONFIRMATION_MKK:
                return FactoringApplicationStatus.CREATED.name();
            case APPROVED:
                return FactoringApplicationStatus.APPROVED.name();
            case DUPLICATED:
            case CANCELLED:
            case REJECTED:
                return FactoringApplicationStatus.CANCELLED.name();
            case ON_HOLD:
                return FactoringApplicationStatus.CREATED.name();
            case COMPLETED:
                return FactoringApplicationStatus.APPROVED.name();
            case IN_PROGRESS:
            case PROCESSING:
                return FactoringApplicationStatus.CREATED.name();
            default:
                return FactoringApplicationStatus.CANCELLED.name();

        }
    }
}
