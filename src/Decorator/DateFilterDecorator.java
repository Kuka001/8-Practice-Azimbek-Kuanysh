package Decorator;

public class DateFilterDecorator extends ReportDecorator {
    public DateFilterDecorator(IReport report) {
        super(report);
    }

    @Override
    public String Generate() {
        return super.Generate() + ", отфильтрованный по дате";
    }
}