package Pong.state;

import Pong.Command;
import Pong.model.MenuModel;

public class MenuState extends State{
    public MenuState(MenuModel model){super(model);}
    @Override
    public void setView(){}

    @Override
    public void setController() {}

    @Override
    public Command getCommand() {
        return null;
    }

}
