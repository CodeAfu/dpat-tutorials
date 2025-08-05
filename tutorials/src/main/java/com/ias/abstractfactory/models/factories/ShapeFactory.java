package com.ias.abstractfactory.models.factories;

import com.ias.abstractfactory.models.Shape;
import com.ias.abstractfactory.models.shapes.Circle;
import com.ias.abstractfactory.models.shapes.Rectangle;
import com.ias.abstractfactory.models.shapes.Square;
import com.ias.abstractfactory.models.types.ShapeType;

public class ShapeFactory extends AbstractFactory {
    private Shape shape;

    public Shape getShape(ShapeType s) {
        switch (s) {
            case SQUARE -> shape = new Square();
            case RECTANGLE -> shape = new Rectangle();
            case CIRCLE -> shape = new Circle();
        }

        return shape;
    }
}
