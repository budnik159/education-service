package ru.study.msdemo.educationservice.enums;

public enum Status {

    CREATED("Заявка создана"),
    BUDGETFAILED("Отказано в выделении бюджета"),
    BUDGETALLOCATED("Бюджет выделен"),
    RESOURCESFAILED("Сотрудник недоступен в указанный период"),
    RESOURCESPASSED("Сотрудник доступен в указанный период"),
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
