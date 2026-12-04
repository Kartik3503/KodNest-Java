package opps;

public class Mobile {
    String brand;
    String model;
    double price;
    int batteryPercentage;
    boolean is5G;

    void makeCall() {
        System.out.println("Making a call");
    }

    void sendMessage() {
        System.out.println("Sending a message");
    }

    void playMusic() {
        System.out.println("Playing music");
    }

    void chargeMobile() {
        batteryPercentage = batteryPercentage + 10;
        System.out.println("Updated Battery Percentage: " + batteryPercentage + "%");
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Battery Percentage: " + batteryPercentage + "%");
        System.out.println("5G Supported: " + is5G);
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.brand = "Samsung";
        m1.model = "Galaxy S24";
        m1.price = 79999.0;
        m1.batteryPercentage = 75;
        m1.is5G = true;

        m1.makeCall();
        m1.sendMessage();
        m1.playMusic();
        m1.chargeMobile();
        m1.displayDetails();
    }
}
