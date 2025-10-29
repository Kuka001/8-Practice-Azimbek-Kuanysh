package Decorator;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Демонстрация паттерна Декоратор ---");

        IReport salesReport = new SalesReport();
        System.out.println("Базовый отчет: " + salesReport.Generate());

        IReport filteredSalesReport = new DateFilterDecorator(salesReport);
        System.out.println("Отчет с фильтром: " + filteredSalesReport.Generate());

        IReport sortedAndFilteredReport = new SortingDecorator(new DateFilterDecorator(new SalesReport()));
        System.out.println("Отчет с фильтром и сортировкой: " + sortedAndFilteredReport.Generate());

        IReport complexUserReport = new PdfExportDecorator(new SortingDecorator(new UserReport()));
        System.out.println("Сложный отчет по пользователям: " + complexUserReport.Generate());

        IReport fullSalesReport = new CsvExportDecorator(new SortingDecorator(new DateFilterDecorator(new SalesReport())));
        System.out.println("Полный отчет по продажам: " + fullSalesReport.Generate());
    }
}