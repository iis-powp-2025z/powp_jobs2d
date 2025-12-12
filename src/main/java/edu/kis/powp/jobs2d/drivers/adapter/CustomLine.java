package edu.kis.powp.jobs2d.drivers.adapter;

import edu.kis.legacy.drawer.shape.line.AbstractLine;
import java.awt.Color;

/**
 * Mutable line implementation decoupled from LineFactory presets.
 */
public class CustomLine extends AbstractLine {

    public CustomLine() {
        this(Color.BLACK, 1.0f, false);
    }

    public CustomLine(Color color, float thickness, boolean dotted) {
        this.color = color;
        this.thickness = thickness;
        this.dotted = dotted;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setThickness(float thickness) {
        this.thickness = thickness;
    }

    public void setDotted(boolean dotted) {
        this.dotted = dotted;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        CustomLine clone = new CustomLine(color, thickness, dotted);
        clone.setStartCoordinates(startX, startY);
        clone.setEndCoordinates(endX, endY);
        return clone;
    }
}

