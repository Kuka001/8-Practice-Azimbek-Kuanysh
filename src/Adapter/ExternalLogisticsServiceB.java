package Adapter;

public class ExternalLogisticsServiceB {
    public void SendPackage(String packageInfo) {
        System.out.println("Служба Б: Посылка '" + packageInfo + "' передана курьеру.");
    }

    public String CheckPackageStatus(String trackingCode) {
        return "Служба Б: Статус посылки " + trackingCode + " - на складе.";
    }
}