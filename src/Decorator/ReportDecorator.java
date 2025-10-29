package Decorator;

public abstract class ReportDecorator implements IReport {
    protected IReport decoratedReport;

    public ReportDecorator(IReport report) {
        this.decoratedReport = report;
    }

    @Override
    public String Generate() {
        return decoratedReport.Generate();
    }
}