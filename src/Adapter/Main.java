package Adapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n--- Демонстрация паттерна Адаптер ---");

        IInternalDeliveryService internalService = DeliveryServiceFactory.getDeliveryService("INTERNAL");
        internalService.DeliverOrder("101");
        System.out.println(internalService.GetDeliveryStatus("101"));

        System.out.println();

        IInternalDeliveryService serviceA = DeliveryServiceFactory.getDeliveryService("EXT-A");
        serviceA.DeliverOrder("202-item");
        System.out.println(serviceA.GetDeliveryStatus("202-item"));

        System.out.println();

        IInternalDeliveryService serviceB = DeliveryServiceFactory.getDeliveryService("EXT-B");
        serviceB.DeliverOrder("303");
        System.out.println(serviceB.GetDeliveryStatus("303"));
    }
}