package Pong.model.creator.factory;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.ScoreBoardModel;
import Pong.model.creator.elements.BallCreator;
import Pong.model.creator.elements.PaddleCreator;
import Pong.model.elements.PowerBoxModel;

import java.util.ArrayList;
import java.util.List;

public class DefaultCourtFactory extends CourtFactory{
    private CourtModel courtModel;
    private BallCreator ballCreator;
    private GUI gui;
    private PaddleCreator paddleCreator;

    public DefaultCourtFactory(GUI gui){
        this.gui = gui;
        courtModel = new CourtModel();
        createElements();
    }
    @Override
    public void createElements() {
        courtModel.getBalls().clear();
        courtModel.getPaddles().clear();
        courtModel.getPowerBoxes().clear();
        ballCreator.create(courtModel.getBalls());
        paddleCreator.create(courtModel.getPaddles(), gui);
    }
}
