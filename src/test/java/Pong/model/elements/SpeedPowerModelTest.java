package elements;

import Pong.model.elements.BallModel;
import Pong.model.elements.SpeedPowerModel;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;
public class SpeedPowerModelTest {
    SpeedPowerModel speedPower = new SpeedPowerModel();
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
