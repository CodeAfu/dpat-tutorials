package com.ias.abstractfactory.models.colors;

import com.ias.abstractfactory.models.Color;

public class Red implements Color {

    @Override
    public void fill() {
        System.out.println("Coloring Red...");
    }
    
}
