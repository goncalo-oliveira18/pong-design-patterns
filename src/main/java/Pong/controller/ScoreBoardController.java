package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreboardModel;
import Pong.view.MenuView;
import Pong.view.ScoreBoardView;

public class ScoreBoardController extends Controller<ScoreboardModel> {
    public ScoreBoardController(ScoreboardModel model, GUI gui) {
        super(model, gui);
    }
    @Override
    protected void setView(GUI gui) {
        view=new ScoreBoardView(model, gui);
    }

    @Override
    protected void processKey(Game game) {
    }

    @Override
    public void execute(Game game) {
        draw();
    }
}
