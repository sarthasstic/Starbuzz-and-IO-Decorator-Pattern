package org.coffee.condiments;

import org.coffee.Beverage;
import org.coffee.CondimentDecorator;

public class SteamedMilk extends CondimentDecorator {

    public SteamedMilk(Beverage beverage){
        this.beverage=beverage;
    }
    public String getDescription(){
        return beverage.getDescription()+"Steamed Milk";
    }
    public double cost(){
        return beverage.cost();
    }

}
