package org.coffee.beverages;

import org.coffee.Beverage;

public class Decaf extends Beverage {

    public Decaf(){
        description="This is decaf";
    }
    public double cost(){
        return 1.05;
    }
}
