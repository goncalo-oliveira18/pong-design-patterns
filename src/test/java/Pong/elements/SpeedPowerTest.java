import Pong.Position;
import Pong.elements.Ball;
import Pong.elements.SpeedPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
public class SpeedPowerTest {
    SpeedPower speedPower = new SpeedPower();
    @Test
    public void testApplyPower(){
        Ball ball = Mockito.mock(Ball.class);
        Mockito.when(ball.getSpeed()).thenReturn(3);
        speedPower.applyPower(ball);
        verify(ball, times(1)).setSpeed(6);

    }


}
