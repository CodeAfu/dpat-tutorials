package com.ias.abstractfactory.models.shapes;

import com.ias.abstractfactory.models.Shape;

public class Rectangle implements Shape {

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle...");
    }
    
}
