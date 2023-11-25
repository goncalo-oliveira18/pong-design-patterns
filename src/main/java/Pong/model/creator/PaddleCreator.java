package Pong.model.creator;

import Pong.model.elements.*;

public class PaddleCreator extends ElementCreator<PaddleModel> {
    int numberOfPaddles = 2;
    PaddleStrategy paddleStrategy;
    public PaddleCreator(){}
    @Override
    public PaddleModel create(int x, int y, int width, int height) {
        for(int i = 1; i <= numberOfPaddles; i++){
            if(i == 1){
                paddleStrategy = new PaddleOneStrategy();
            }
            else if(i == 2){
                paddleStrategy = new PaddleTwoStrategy();
            }
            return new PaddleModel(x, y, width, height, paddleStrategy);
        }
        return null;
    }
}
