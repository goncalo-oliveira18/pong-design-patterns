package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreboardModel;
import Pong.view.ScoreBoardView;

public class ScoreBoardController extends Controller<ScoreboardModel> {
    public ScoreBoardController(ScoreboardModel model) {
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
