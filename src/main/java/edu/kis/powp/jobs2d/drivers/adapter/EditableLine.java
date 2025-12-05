package edu.kis.powp.jobs2d.drivers.adapter;

import edu.kis.legacy.drawer.shape.line.AbstractLine;
import java.awt.Color;

public class EditableLine extends AbstractLine {

    public EditableLine() {
        super();
        this.color = Color.BLACK;
        this.thickness = 3.0f;
        this.dotted = false;
    }
    public void setCurrentColor(Color color) {
        this.color = color;
    }

    public void setCurrentThickness(float thickness) {
        this.thickness = thickness;
    }

    public void setDotted(boolean dotted) {
        this.dotted = dotted;
    }
}