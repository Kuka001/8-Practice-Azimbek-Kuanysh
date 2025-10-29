package Adapter;

public class LogisticsAdapterB implements IInternalDeliveryService {
    private ExternalLogisticsServiceB externalServiceB;

    public LogisticsAdapterB(ExternalLogisticsServiceB service) {
        this.externalServiceB = service;
    }

    @Override
    public void DeliverOrder(String orderId) {
        externalServiceB.SendPackage("Заказ #" + orderId);
    }

    @Override
    public String GetDeliveryStatus(String orderId) {
        return externalServiceB.CheckPackageStatus("TRACK-" + orderId);
    }
}