package com.ojash.properties.inheritence;

public class BoxDesign extends BoxPrice{
    String design;

    public BoxDesign(){
        super(); // calls the constructor of the inherited class (BoxPrince)
        this.design = "Sleak";
    }
}
