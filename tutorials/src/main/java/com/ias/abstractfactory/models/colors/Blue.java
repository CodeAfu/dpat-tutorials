package com.ias.abstractfactory.models.colors;

import com.ias.abstractfactory.models.Color;

public class Blue implements Color {

    @Override
    public void fill() {
        System.out.println("Coloring Blue...");
    }
    
}
