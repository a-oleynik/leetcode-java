package com.oleynik.java.leetcode.houserobber;

import java.util.ArrayList;
import java.util.List;

public class Camping {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("water", 3, 10));
        products.add(new Product("book", 1, 3));
        products.add(new Product("food", 2, 9));
        products.add(new Product("jacket", 2, 5));
        products.add(new Product("camera", 1, 6));
    }

    public static List<Product> getOptimalProductList(int maxVolume, List<Product> products) {
        List<Product> current = new ArrayList<>();
        List<Product> previous = new ArrayList<>();
        Product currentProduct;
        for (int i = 0; i < products.size(); i++) {
            currentProduct = products.get(i);
            for (int j = 0; j < maxVolume; j++) {
                if (currentProduct.getVolume() < maxVolume) {
                    continue;
                }
                if (currentProduct.getVolume() == maxVolume) {
                    
                }
            }

        }
    }

}
