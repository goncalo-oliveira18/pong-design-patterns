package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreBoardModel;
import Pong.view.ScoreBoardView;

public class ScoreBoardController extends Controller<ScoreBoardModel> {
    public ScoreBoardController(ScoreBoardModel model) {
        super(model);
    }
    @Override
    protected void setView() {
        view=new ScoreBoardView(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
        view.draw(gui);
    }
}
