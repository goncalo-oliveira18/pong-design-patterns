package Pong.model.game.elements.power;

import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.power.SpeedPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;
public class SpeedPowerModelTest {
    private SpeedPower speedPower;
    @BeforeEach
    public void setup(){
        speedPower = new SpeedPower();
    }

    @Test
    public void testApplyPower(){
        BallModel ball = Mockito.mock(BallModel.class);
        Mockito.when(ball.getSpeed()).thenReturn(3);
        speedPower.applyPower(ball);
        verify(ball, times(1)).setSpeed(6);
        Mockito.when(ball.getSpeed()).thenReturn(6);
        speedPower.applyPower(ball);
        verify(ball, times(1)).setSpeed(12);
    }


}
