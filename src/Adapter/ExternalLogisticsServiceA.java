package Adapter;

public class ExternalLogisticsServiceA {
    public void ShipItem(int itemId) {
        System.out.println("Служба А: Товар " + itemId + " отправлен.");
    }

    public String TrackShipment(int shipmentId) {
        return "Служба А: Отслеживание отправления " + shipmentId + " - доставлено.";
    }
}