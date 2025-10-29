package Decorator;

public class SalesReport implements IReport {
    @Override
    public String Generate() {
        return "Отчет по продажам";
    }
}