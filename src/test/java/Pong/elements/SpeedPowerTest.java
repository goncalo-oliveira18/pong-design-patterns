import Pong.elements.Ball;
import Pong.elements.SpeedPower;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;
public class SpeedPowerTest {
    SpeedPower speedPower = new SpeedPower();
    @Test
    public void testApplyPower(){
        Ball ball = Mockito.mock(Ball.class);
        Mockito.when(ball.getSpeed()).thenReturn(3);
        speedPower.applyPower(ball);
        verify(ball, times(1)).setSpeed(6);
        Mockito.when(ball.getSpeed()).thenReturn(6);
        speedPower.applyPower(ball);
        verify(ball, times(1)).setSpeed(12);
    }


}
