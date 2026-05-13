package org.example.DP.Decorator.Coffee;


/*
* This strategy is used to add additional behaviours at run time
* Firstly create an interface with abstract methods to which you want to add behavior
* Then create concrete class , Create another decorator classs which will have a reference
* of base interface and overrides methods by calling current object methods.
* Now you can keep adding decorators as subclasses of first decorator\
* */
public interface Coffee {

    String getDescription();
    Double getCost();
}
