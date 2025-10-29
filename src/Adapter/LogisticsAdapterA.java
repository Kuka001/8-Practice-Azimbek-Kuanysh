package Adapter;

public class LogisticsAdapterA implements IInternalDeliveryService {
    private ExternalLogisticsServiceA externalServiceA;

    public LogisticsAdapterA(ExternalLogisticsServiceA service) {
        this.externalServiceA = service;
    }

    @Override
    public void DeliverOrder(String orderId) {
        int numericId = Integer.parseInt(orderId.replaceAll("[^0-9]", ""));
        externalServiceA.ShipItem(numericId);
    }

    @Override
    public String GetDeliveryStatus(String orderId) {
        int numericId = Integer.parseInt(orderId.replaceAll("[^0-9]", ""));
        return externalServiceA.TrackShipment(numericId);
    }
}