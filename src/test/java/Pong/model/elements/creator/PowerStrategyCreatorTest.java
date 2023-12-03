package Pong.model.elements.creator;

import Pong.model.creator.elements.power.PowerStrategyBallCreator;
import Pong.model.creator.elements.power.PowerStrategyCreator;
import Pong.model.creator.elements.power.PowerStrategyPaddleCreator;
import Pong.model.elements.power.PowerStrategy;
import Pong.model.elements.power.ReflectionPower;
import Pong.model.elements.power.SpeedPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class PowerStrategyCreatorTest {
    private PowerStrategyBallCreator creator1;
    private PowerStrategyPaddleCreator creator2;
    @BeforeEach
    public void setUp(){
        creator1 = new PowerStrategyBallCreator();
        creator2 = new PowerStrategyPaddleCreator();
    }

    @Test
    public void createReflectionPower() {
        PowerStrategy reflectionPower = creator1.createReflectionPower();
        assertNotNull(reflectionPower);
        assertTrue(reflectionPower instanceof ReflectionPower);
    }

    @Test
    public void createSpeedPower() {
        PowerStrategy speedPower = creator1.createSpeedPower();
        assertNotNull(speedPower);
        assertTrue(speedPower instanceof SpeedPower);
    }
    @Test
    public void createPowerStrategy() {
        PowerStrategyBallCreator creatorSpy = spy(creator1);
        doReturn(new ReflectionPower()).when(creatorSpy).createReflectionPower();
        doReturn(new SpeedPower()).when(creatorSpy).createSpeedPower();

        PowerStrategy powerStrategy1 = creatorSpy.createPowerStrategy(0);
        verify(creatorSpy, times(1)).createReflectionPower();
        assert(powerStrategy1 instanceof ReflectionPower);

        PowerStrategy powerStrategy2 = creatorSpy.createPowerStrategy(1);

        verify(creatorSpy, times(1)).createSpeedPower();
        assert(powerStrategy2 instanceof SpeedPower);
    }
}
