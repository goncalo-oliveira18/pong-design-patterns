import Pong.elements.Ball;
import Pong.elements.ReflectionPower;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;
public class ReflectionPowerTest {

    ReflectionPower reflectionPower = new ReflectionPower();
    @Test
    public void testApplyPower(){
        Ball ball = Mockito.mock(Ball.class);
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
