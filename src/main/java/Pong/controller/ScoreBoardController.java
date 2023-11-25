package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreBoardModel;
import Pong.view.ScoreBoardView;

public class ScoreBoardController extends Controller<ScoreBoardModel> {
    public ScoreBoardController(ScoreBoardModel model, GUI gui) {
        super(model, gui);
    }
    @Override
    protected void setView(GUI gui) {
        view=new ScoreBoardView(model, gui);
    }

    @Override
    public void execute(Game game) {
        draw();
    }
}
