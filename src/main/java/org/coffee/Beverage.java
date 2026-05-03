package org.coffee;

public abstract class Beverage {
    // This beverage is an abstract class-> what does this mean ?? This basically means that how a beverage should look like or basic things it can have for now we only have description and cost.
    //This will have two methods getDescription() and cost()

    public String description="Unknown Beverage";

    public String getDescription(){
        return description;
    };

    public abstract double cost();

}


