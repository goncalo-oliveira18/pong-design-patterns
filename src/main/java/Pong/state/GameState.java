package Pong.state;

import Pong.Command;
import Pong.model.Model;

public class GameState extends State{
    public GameState(Model model) {
        super(model);
    }
    @Override
    public void setView(){
    }

    @Override
    public void setController() {

    }

    @Override
    public Command getCommand() {
        return null;
    }
}
