package Pong.state;

import Pong.Command;
import Pong.model.Model;

public class GameState extends State{
    public GameState() {

        //super(gui);
    }
    @Override
    public void createController() {

    }
    @Override
    public Command getCommand() {
        return null;
    }
}
