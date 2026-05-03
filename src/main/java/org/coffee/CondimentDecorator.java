package org.coffee;

public abstract class CondimentDecorator extends Beverage {
    public Beverage beverage;   //This is the beverage that each decorator will be wrapping.
    // We are using the Beverage supertype to refer to the beverage so the Decorator can wrap any beverage


    public abstract String getDescription();

    //We're also going to require that the condiment decorator all reimplement the getDescription method.
}
