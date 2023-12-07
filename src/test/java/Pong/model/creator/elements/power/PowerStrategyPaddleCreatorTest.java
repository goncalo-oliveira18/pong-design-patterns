package Pong.model.creator.elements.power;

import Pong.model.game.elements.power.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class PowerStrategyPaddleCreatorTest {
    private PowerStrategyPaddleCreator creator;
    @BeforeEach
    public void setUp(){
        creator = new PowerStrategyPaddleCreator();
    }
    @Test
    public void createEnlargePower() {
        PowerStrategy enlargePower = creator.createEnlargePower();
        assertNotNull(enlargePower);
        assertTrue(enlargePower instanceof EnlargePower);
    }
    @Test
    public void createInvertPower() {
        PowerStrategy invertPower = creator.createInvertPower();
        assertNotNull(invertPower);
        assertTrue(invertPower instanceof InvertPower);
    }
    @Test
    public void createPowerStrategy() {
        PowerStrategyPaddleCreator creatorSpy = spy(creator);
        doReturn(new EnlargePower()).when(creatorSpy).createEnlargePower();
        doReturn(new InvertPower()).when(creatorSpy).createInvertPower();

        PowerStrategy powerStrategy1 = creatorSpy.createPowerStrategy(0);
        verify(creatorSpy, times(1)).createInvertPower();
        verify(creatorSpy, times(0)).createEnlargePower();
        assert(powerStrategy1 instanceof InvertPower);


        reset(creatorSpy);
        PowerStrategy powerStrategy2 = creatorSpy.createPowerStrategy(1);
        verify(creatorSpy, times(1)).createEnlargePower();
        verify(creatorSpy, times(0)).createInvertPower();
        assert(powerStrategy2 instanceof EnlargePower);
    }
}
