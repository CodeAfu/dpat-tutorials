package com.ias.abstractfactory.models.factories;


import com.ias.abstractfactory.models.Color;
import com.ias.abstractfactory.models.colors.Blue;
import com.ias.abstractfactory.models.colors.Green;
import com.ias.abstractfactory.models.colors.Red;
import com.ias.abstractfactory.models.types.ColorType;

public class ColorFactory extends AbstractFactory {
    private Color color;

    public Color getColor(ColorType c) {
        switch (c) {
            case RED -> this.color = new Red();
            case GREEN -> this.color = new Green();
            case BLUE -> this.color = new Blue();
        }

        return color;
    }
}
