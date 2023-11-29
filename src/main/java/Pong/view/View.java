package Pong.view;

import Pong.GUI.GUI;

import java.io.IOException;


public abstract class View <T> {
    protected T model;

    public View(T model){
        this.model = model;
    }
    public abstract void drawElements(GUI gui);
    public void draw(GUI gui) throws IOException {
        gui.clear();
        drawElements(gui);
        gui.refresh();
    }

}
