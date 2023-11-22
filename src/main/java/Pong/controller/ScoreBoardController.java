package Pong.controller;

import Pong.Game;
import Pong.model.ScoreboardModel;
import Pong.view.MenuView;
import Pong.view.ScoreBoardView;

public class ScoreBoardController extends Controller<ScoreboardModel> {
    public ScoreBoardController(ScoreboardModel model) {
        super(model);
    }
    @Override
    protected void setView() {
        view=new ScoreBoardView(getModel());
    }

    @Override
    protected void processKey(Game game) {
    }

    @Override
    public void execute(Game game) {
        draw();
    }
}
