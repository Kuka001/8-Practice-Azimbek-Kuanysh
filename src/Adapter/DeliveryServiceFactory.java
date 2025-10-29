package Adapter;

public class DeliveryServiceFactory {
    public static IInternalDeliveryService getDeliveryService(String serviceType) {
        if ("INTERNAL".equalsIgnoreCase(serviceType)) {
            return new InternalDeliveryService();
        } else if ("EXT-A".equalsIgnoreCase(serviceType)) {
            return new LogisticsAdapterA(new ExternalLogisticsServiceA());
        } else if ("EXT-B".equalsIgnoreCase(serviceType)) {
            return new LogisticsAdapterB(new ExternalLogisticsServiceB());
        }
        return null;
    }
}