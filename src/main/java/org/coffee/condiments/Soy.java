package org.coffee.condiments;

import org.coffee.Beverage;
import org.coffee.CondimentDecorator;

public class Soy extends CondimentDecorator {

    public Soy(Beverage beverage){
        this.beverage=beverage;
    }

    public String getDescription(){
        return beverage.getDescription()+"Soy";
    }
    public double cost(){
        return beverage.cost()+0.15;
    }

}
