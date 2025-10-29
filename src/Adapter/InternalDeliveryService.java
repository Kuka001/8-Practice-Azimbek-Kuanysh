package Adapter;

public class InternalDeliveryService implements IInternalDeliveryService {
    @Override
    public void DeliverOrder(String orderId) {
        System.out.println("Внутренняя служба: Заказ " + orderId + " отправлен на доставку.");
    }

    @Override
    public String GetDeliveryStatus(String orderId) {
        return "Внутренняя служба: Заказ " + orderId + " в пути.";
    }
}