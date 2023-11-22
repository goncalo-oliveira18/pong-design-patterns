package Pong.state;

import Pong.Command;
import Pong.controller.CourtController;
import Pong.controller.MenuController;
import Pong.model.Model;

public class GameState extends State{
    public GameState() {

        //super(gui);
    }
    @Override
    public void createController() {
        controller = new CourtController();
    }
    @Override
    public Command getCommand() {
        return null;
    }
}
