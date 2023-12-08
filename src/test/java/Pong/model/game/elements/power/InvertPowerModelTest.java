package Pong.model.game.elements.power;

import Pong.model.game.elements.PaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class InvertPowerModelTest {
    private InvertPower invertPower;
    private PaddleModel paddleModel;
    @BeforeEach
    public void setUp(){
        invertPower=new InvertPower();
        paddleModel=mock(PaddleModel.class);
    }
    @Test
    public void applyPowerTest(){
        invertPower.applyPower(paddleModel);
        verify(paddleModel,times(1)).invert();
    }
}
