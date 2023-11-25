package Pong.model.elements.creator;

import Pong.controller.elements.PaddleController;
import Pong.model.Position;
import Pong.model.creator.PowerBoxCreator;
import Pong.model.creator.PowerStrategyCreator;
import Pong.model.elements.PowerStrategy;
import Pong.model.elements.ReflectionPower;
import Pong.model.elements.SpeedPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class PowerStrategyCreatorTest {
    private PowerStrategyCreator creator;
    @BeforeEach
    public void setUp(){
        creator = new PowerStrategyCreator();
    }

    @Test
    public void createReflectionPower() {
        PowerStrategy reflectionPower = creator.createReflectionPower();
        assertNotNull(reflectionPower);
        assertTrue(reflectionPower instanceof ReflectionPower);
    }

    @Test
    public void createSpeedPower() {
        PowerStrategy speedPower = creator.createSpeedPower();
        assertNotNull(speedPower);
        assertTrue(speedPower instanceof SpeedPower);
    }
    @Test
    public void createPowerStrategy() {
        PowerStrategyCreator creatorSpy = spy(creator);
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
