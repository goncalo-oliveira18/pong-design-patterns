package Pong.state;

import Pong.Command;
import Pong.controller.MenuController;
import Pong.model.MenuModel;
import Pong.model.Model;

public class MenuState extends State{
    public MenuState() { //Vai receber Gui do Game
        //super(gui);
    }
    @Override
    public Model createModel() {
        return new MenuModel();
    }
    @Override
    public void createController(Model model) {
        controller = new MenuController(model);
    }
    @Override
    public Command getCommand() {
        return null;
    }


}
