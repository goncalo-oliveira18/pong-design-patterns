package Pong.model.creator.elements;

import Pong.model.CourtModel;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;

import java.util.List;

public class BallCreator extends ElementCreator<BallModel> {
    private int numberOfBalls = 1;

    @Override
    public void create(List<BallModel> elementModelList) {
        for(int i = 1; i <= numberOfBalls; i++){
            elementModelList.add(new BallModel((CourtModel.getCourtWidth()/2)-(CourtModel.getBallDiameter()/2),(CourtModel.getCourtHeight()/2)-(CourtModel.getBallDiameter()/2),CourtModel.getBallDiameter(), CourtModel.getBallDiameter()));
          // elementModelList.add(new BallModel(CourtModel.getCourtWidth() / 2 +2,CourtModel.getCourtHeight()/2, CourtModel.getBallDiameter()));

        }
    }
}
