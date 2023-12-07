package Pong.model.creator.elements.power;

import Pong.model.game.elements.power.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class PowerStrategyBallCreatorTest {
    private PowerStrategyBallCreator creator1;
    @BeforeEach
    public void setUp(){
        creator1 = new PowerStrategyBallCreator();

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
    public void createTeleportPower(){
        PowerStrategy teleportPower= creator1.createTeleportPower();
        assertNotNull(teleportPower);
        assertTrue(teleportPower instanceof TeleportPower);
    }
    @Test
    public void createPowerStrategy() {
        PowerStrategyBallCreator creatorSpy = spy(creator1);
        doReturn(new ReflectionPower()).when(creatorSpy).createReflectionPower();
        doReturn(new SpeedPower()).when(creatorSpy).createSpeedPower();
        doReturn(new TeleportPower()).when(creatorSpy).createTeleportPower();
        PowerStrategy powerStrategy1 = creatorSpy.createPowerStrategy(0);
        verify(creatorSpy, times(1)).createReflectionPower();
        verify(creatorSpy, times(0)).createSpeedPower();
        verify(creatorSpy, times(0)).createTeleportPower();
        assert(powerStrategy1 instanceof ReflectionPower);


        reset(creatorSpy);
        PowerStrategy powerStrategy2 = creatorSpy.createPowerStrategy(1);
        verify(creatorSpy, times(0)).createReflectionPower();
        verify(creatorSpy, times(1)).createSpeedPower();
        verify(creatorSpy, times(0)).createTeleportPower();
        assert(powerStrategy2 instanceof SpeedPower);


        reset(creatorSpy);
        PowerStrategy powerStrategy3 = creatorSpy.createPowerStrategy(2);
        verify(creatorSpy, times(0)).createReflectionPower();
        verify(creatorSpy, times(0)).createSpeedPower();
        verify(creatorSpy, times(1)).createTeleportPower();
        assert(powerStrategy3 instanceof TeleportPower);


    }
}
