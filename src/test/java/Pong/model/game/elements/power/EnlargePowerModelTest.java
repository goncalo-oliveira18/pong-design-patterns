package Pong.model.game.elements.power;

import Pong.model.game.elements.PaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class EnlargePowerModelTest {
    private EnlargePower enlargePower;
    private PaddleModel paddleModel;
    @BeforeEach
    public void setUp(){
        enlargePower=new EnlargePower();
        paddleModel=mock(PaddleModel.class);
    }
    @Test
    public void applyPowerTest(){
        when(paddleModel.getHeight()).thenReturn(8);
        enlargePower.applyPower(paddleModel);
        verify(paddleModel,times(1)).setHeight(11);
        when(paddleModel.getHeight()).thenReturn(12);
        enlargePower.applyPower(paddleModel);
        verify(paddleModel,times(1)).setHeight(15);

    }


}
