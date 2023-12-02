package Pong.model.elements;

import Pong.MyRandom;
import Pong.model.CourtModel;
import Pong.model.Position;

public class TeleportPower implements PowerStrategy<BallModel> {
    public TeleportPower(){}
    @Override
    public void applyPower(BallModel ball) {
        MyRandom random = new MyRandom();
        int randomX = random.nextInt() % CourtModel.getCourtWidth();
        while(randomX < 6 || randomX > CourtModel.getCourtWidth() - 6){
            randomX = random.nextInt() % CourtModel.getCourtWidth();
        }
        int randomY = random.nextInt() % CourtModel.getCourtHeight();
        while(randomY < 2 || randomY > CourtModel.getCourtHeight() - 2){
            randomY = random.nextInt() % CourtModel.getCourtHeight();
        }
        ball.setPosition(new Position(randomX, randomY));

    }
}
