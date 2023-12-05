package Pong.model.creator.elements;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.PaddleOneStrategy;
import Pong.model.game.elements.PaddleStrategy;
import Pong.model.game.elements.PaddleTwoStrategy;

import java.util.List;

public class PaddleCreator extends ElementCreator<PaddleModel> {
    int numberOfPaddles = 2;

    public PaddleCreator(){}
    @Override
    public void create(List<PaddleModel> elementModelList) {
        for(int i = 1; i <= numberOfPaddles; i++){
            if(i == 1){
                PaddleStrategy paddleStrategy = new PaddleOneStrategy();
                elementModelList.add(new PaddleModel(0,(CourtModel.getCourtHeight()/2)-(CourtModel.getPaddleHeight()/2), CourtModel.getPaddleWidth(), CourtModel.getPaddleHeight(), paddleStrategy));
              //  elementModelList.add(new PaddleModel(CourtModel.getCourtWidth() / 2 +2,CourtModel.getCourtHeight()/2, CourtModel.getPaddleWidth(), CourtModel.getPaddleHeight(), paddleStrategy));

            }
            else if(i == 2){
                PaddleStrategy paddleStrategy = new PaddleTwoStrategy();
                elementModelList.add(new PaddleModel(CourtModel.getCourtWidth()-CourtModel.getPaddleWidth(),(CourtModel.getCourtHeight()/2)-(CourtModel.getPaddleHeight()/2), CourtModel.getPaddleWidth(), CourtModel.getPaddleHeight(), paddleStrategy));
            }
        }
    }
}
