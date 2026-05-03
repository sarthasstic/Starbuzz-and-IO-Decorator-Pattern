package org.coffee.beverages;

import org.coffee.Beverage;

public class Espresso extends Beverage {

    public String getDescription() {
        return "This is espresso";
    }

    @Override
    public double cost() {
        return 1.99;
    }
}
