package Pong.view;

import Pong.GUI.GUI;


public abstract class View <T> {
    protected T model;
    //protected Gui gui;
    public View(T model){
        this.model = model;
    }
    public abstract void draw(GUI gui);

}
