package Pong.view;

import Pong.model.Model;

public abstract class View {
    protected Model model;
    //protected Gui gui;
    public View(Model model){
        this.model = model;
    }
    public abstract void draw();

}
