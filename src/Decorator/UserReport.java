package Decorator;

public class UserReport implements IReport {
    @Override
    public String Generate() {
        return "Отчет по пользователям";
    }
}