package main;

import models.Stock;
import trees.AVLTree;

public class Main {
    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        tree.insert(new Stock(1, "TCS", 3500, 1000));
        tree.insert(new Stock(2, "INFY", 1500, 2000));
        tree.insert(new Stock(3, "RELIANCE", 2800, 1500));
        tree.insert(new Stock(4, "HDFC", 1700, 1200));

        System.out.println("Stocks sorted by price:");
        tree.display();
    }
}