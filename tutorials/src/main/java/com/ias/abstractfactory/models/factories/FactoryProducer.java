package com.ias.abstractfactory.models.factories;

import com.ias.abstractfactory.models.types.FactoryType;

public class FactoryProducer {
    public static AbstractFactory getFactory(FactoryType factoryType) {
        switch (factoryType) {
            case SHAPE: return new ShapeFactory();
            case COLOR: return new ColorFactory();
        }
        return null;
    }
}
