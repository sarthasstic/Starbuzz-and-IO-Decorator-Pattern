package org.coffee.beverages;

import org.coffee.Beverage;

public class HouseBlend extends Beverage {
    public HouseBlend(){
        description="This is house blend coffee (I have no idea what it is)";
    }
    public double cost(){
        return 0.89;
    }
}
