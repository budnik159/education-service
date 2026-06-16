package ru.study.msdemo.educationservice.enums;

public enum Status {

    CREATED("Заявка создана"),
    BUDGET_FAILED("Отказано в выделении бюджета"),
    BUDGET_ALLOCATED("Бюджет выделен"),
    RESOURCES_FAILED("Сотрудник недоступен в указанный период"),
    RESOURCES_PASSED("Сотрудник доступен в указанный период"),
    APPROVED("Заявка подтверждена"),
    SUCCESS("Заявка успешна"),
    CANCEL("Заявка отменена"),
    FINISHED("Заявка выполнена");

    private String message;


    Status(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
