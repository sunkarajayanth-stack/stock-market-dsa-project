package models;

public class Stock {
    private int id;
    private String name;
    private double price;
    private int volume;

    // Constructor
    public Stock(int id, String name, double price, int volume) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.volume = volume;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getVolume() {
        return volume;
    }

    // Setters (for updates)
    public void setPrice(double price) {
        this.price = price;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    // Display method (very useful)
    public void display() {
        System.out.println("ID: " + id +
                           ", Name: " + name +
                           ", Price: " + price +
                           ", Volume: " + volume);
    }
}
