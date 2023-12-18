package Pong.model.game.elements.power;

import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class PowerBoxModelTest {
    private PowerBoxPaddleModel powerBoxPaddleModel;
    private PowerBoxBallModel powerBoxBallModel;
    private PowerStrategy powerStrategy;
    @BeforeEach
    public void setUp(){
         powerStrategy = mock(PowerStrategy.class);
         powerBoxPaddleModel = new PowerBoxPaddleModel(2, 2, 2, 2, powerStrategy);
         powerBoxBallModel = new PowerBoxBallModel(2, 2, 2, 2, powerStrategy);
    }
    @Test
    public void applyPowerTest(){
        PaddleModel paddleModel = mock(PaddleModel.class);
        verifyNoInteractions(powerStrategy);
        powerBoxPaddleModel.applyPower(paddleModel);
        verify(powerStrategy, times(1)).applyPower(paddleModel);
        BallModel ballModel = mock(BallModel.class);
        powerBoxBallModel.applyPower(ballModel);
        verify(powerStrategy, times(1)).applyPower(ballModel);
        verifyNoMoreInteractions(powerStrategy);

    }
}
