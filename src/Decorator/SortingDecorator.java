package Decorator;

public class SortingDecorator extends ReportDecorator {
    public SortingDecorator(IReport report) {
        super(report);
    }

    @Override
    public String Generate() {
        return super.Generate() + ", отсортированный по определенному критерию";
    }
}