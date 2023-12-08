package Pong.model.game.elements.power;

import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.power.ReflectionPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;
public class ReflectionPowerModelTest {

    private ReflectionPower reflectionPower;
    @BeforeEach
    public void setup(){
        reflectionPower = new ReflectionPower();
    }
    @Test
    public void testApplyPower(){
        BallModel ball = Mockito.mock(BallModel.class);
        Mockito.when(ball.getXDirection()).thenReturn(1);
        Mockito.when(ball.getYDirection()).thenReturn(1);
        reflectionPower.applyPower(ball);
        verify(ball, times(1)).setXDirection(-1);
        verify(ball, times(1)).setYDirection(-1);

        Mockito.when(ball.getXDirection()).thenReturn(-1);
        Mockito.when(ball.getYDirection()).thenReturn(-1);
        reflectionPower.applyPower(ball);
        verify(ball, times(1)).setXDirection(1);
        verify(ball, times(1)).setYDirection(1);
    }


}
