package edu.mce.ashwini.MobileShop.utils;

import edu.mce.ashwini.MobileShop.models.Mobile;

import java.util.function.Predicate;

public class BrandFilter implements Predicate<Mobile> {
    private String brand;
    public BrandFilter(String brand){
        this.brand= brand;

    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
}
