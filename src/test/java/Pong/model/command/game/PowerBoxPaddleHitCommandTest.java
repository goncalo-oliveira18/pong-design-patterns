package Pong.model.command.game;

import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;

public class PowerBoxPaddleHitCommandTest {
    private PowerBoxPaddleHitCommand command;
    private PaddleModel paddleModel;
    private PowerBoxPaddleModel powerBoxPaddleModel;
    @BeforeEach
    public void setUp(){
        paddleModel = mock(PaddleModel.class);
        powerBoxPaddleModel = mock(PowerBoxPaddleModel.class);
        command = new PowerBoxPaddleHitCommand(powerBoxPaddleModel, paddleModel);
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        doNothing().when(powerBoxPaddleModel).applyPower(paddleModel);
        command.execute();
        verify(powerBoxPaddleModel, times(1)).applyPower(paddleModel);
        verifyNoMoreInteractions(powerBoxPaddleModel, paddleModel);
    }
}


