package com.ias.abstractfactory.models.factories;


import com.ias.abstractfactory.models.Color;
import com.ias.abstractfactory.models.Shape;
import com.ias.abstractfactory.models.types.ColorType;
import com.ias.abstractfactory.models.types.ShapeType;

public abstract class AbstractFactory {
    public Shape getShape(ShapeType shape) {
        return null;
    }

    public Color getColor(ColorType color) {
        return null;
    }
}
