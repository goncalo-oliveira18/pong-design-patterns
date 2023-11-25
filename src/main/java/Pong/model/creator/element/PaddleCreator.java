package Pong.model.creator.element;

import Pong.model.CourtModel;
import Pong.model.elements.*;

public class PaddleCreator extends ElementCreator<PaddleModel> {
    int numberOfPaddles = 2;

    public PaddleCreator(){}
    @Override
    public PaddleModel create() {
        for(int i = 1; i <= numberOfPaddles; i++){
            if(i == 1){
                PaddleStrategy paddleStrategy = new PaddleOneStrategy();
                return new PaddleModel(0,(CourtModel.getCourtHeight()/2)-(CourtModel.getPaddleHeight()/2), CourtModel.getPaddleWidth(), CourtModel.getPaddleHeight(), paddleStrategy);
            }
            else if(i == 2){
                PaddleStrategy paddleStrategy = new PaddleTwoStrategy();
                return new PaddleModel(CourtModel.getCourtWidth()-CourtModel.getPaddleWidth(),(CourtModel.getCourtHeight()/2)-(CourtModel.getPaddleHeight()/2), CourtModel.getPaddleWidth(), CourtModel.getPaddleHeight(), paddleStrategy);
            }
        }
        return null;
    }
}
