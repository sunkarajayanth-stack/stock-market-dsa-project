package models;

public class Stock {
    private int id;
    private String name;
    private double price;
    private int volume;

    public Stock(int id, String name, double price, int volume) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.volume = volume;
    }

    // ✅ ADD THIS
    public double getPrice() {
        return price;
    }

    // Optional (good practice)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getVolume() {
        return volume;
    }

    public void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Price: " + price +
                ", Volume: " + volume);
    }
}