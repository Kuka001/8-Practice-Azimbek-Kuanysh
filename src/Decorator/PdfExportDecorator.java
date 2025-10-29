package Decorator;

public class PdfExportDecorator extends ReportDecorator {
    public PdfExportDecorator(IReport report) {
        super(report);
    }

    @Override
    public String Generate() {
        return super.Generate() + ", экспортированный в PDF";
    }
}