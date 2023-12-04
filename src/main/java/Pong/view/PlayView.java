package Pong.view;
import Pong.GUI.GUI;
import Pong.model.PlayModel;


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
