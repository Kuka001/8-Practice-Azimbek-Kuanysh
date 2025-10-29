package Adapter;

public interface IInternalDeliveryService {
    void DeliverOrder(String orderId);
    String GetDeliveryStatus(String orderId);
}