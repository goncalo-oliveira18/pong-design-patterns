package elements;

import Pong.model.elements.BallModel;
import Pong.model.elements.ReflectionPowerModel;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;
public class ReflectionPowerModelTest {

    ReflectionPowerModel reflectionPower = new ReflectionPowerModel();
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
