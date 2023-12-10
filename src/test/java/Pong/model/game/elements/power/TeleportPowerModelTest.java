package Pong.model.game.elements.power;


import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


public class TeleportPowerModelTest {
    private TeleportPower teleportPower;
    private BallModel mockBall;
    private BallModel ballModel1;
    private BallModel ballModel2;
    private BallModel ballModel3;
    private List<BallModel> ballModelList=new ArrayList<>();
    @BeforeEach
    public void setUp(){
        teleportPower=new TeleportPower();
        ballModel1=new BallModel(3,3,3);
        ballModel2=new BallModel(7,8,4);
        ballModel3=new BallModel(5,3,2);
        ballModelList.add(ballModel1);
        ballModelList.add(ballModel2);
        ballModelList.add(ballModel3);
        mockBall=mock(BallModel.class);

    }
    @Test
    public void applyPowerTest(){
        for (BallModel ballModel:ballModelList){
            Position position = ballModel.getPosition();
            teleportPower.applyPower(ballModel);
            assert !ballModel.getPosition().equals(position);
            assert(ballModel.getPosition().getX() >= 15 && ballModel.getPosition().getX() < CourtModel.getCourtWidth() - 15);
            assert(ballModel.getPosition().getY() >= 7 && ballModel.getPosition().getY() < CourtModel.getCourtHeight() - 7);
        }
        teleportPower.applyPower(mockBall);
        verify(mockBall,times(1)).setPosition(any(Position.class));

    }
}
