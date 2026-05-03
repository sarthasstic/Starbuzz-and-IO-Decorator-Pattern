package org.coffee;

import org.coffee.beverages.DarkRoast;
import org.coffee.beverages.Espresso;
import org.coffee.condiments.Mocha;
import org.coffee.condiments.Whip;

public class Main {
    public static void main(String[] args) {
        Beverage beverage= new Espresso();
        System.out.println(beverage.getDescription() + "And it costs " + beverage.cost());

        Beverage beverage1=new DarkRoast();
        beverage1= new Mocha(beverage1);
        beverage1=new Mocha(beverage1);
        beverage1= new Whip(beverage1);
        System.out.println(beverage1.getDescription()+"$"+beverage1.cost());
    }
}