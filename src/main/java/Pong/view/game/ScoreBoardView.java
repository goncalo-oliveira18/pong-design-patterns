package Pong.view.game;

import Pong.GUI.GUI;
import Pong.model.game.ScoreBoardModel;
import Pong.view.View;

public class ScoreBoardView extends View<ScoreBoardModel> {

    public ScoreBoardView(ScoreBoardModel model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawScoreBoard(model.getScore1(), model.getScore2());
    }
}
