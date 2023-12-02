package Pong.view;
import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.PlayModel;
import Pong.model.elements.ElementModel;
import Pong.view.elements.BallView;
import Pong.view.elements.ElementView;
import Pong.view.elements.PaddleView;
import Pong.view.elements.PowerBoxView;

import javax.lang.model.element.Element;
import java.util.List;

public class PlayView extends View<PlayModel> {
    private ScoreBoardView scoreBoardView;
    private CourtView courtView;
    public PlayView(PlayModel playModel){
        super(playModel);
    }
    @Override
    public void drawElements(GUI gui){
        scoreBoardView = new ScoreBoardView(model.getScoreBoardModel());
        courtView = new CourtView(model.getCourtModel());
        scoreBoardView.drawElements(gui);
        courtView.drawElements(gui);

    }

}
