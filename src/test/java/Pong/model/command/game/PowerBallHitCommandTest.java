package Pong.model.command.game;

import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;

public class PowerBallHitCommandTest {
    private PowerBoxBallHitCommand command;
    private BallModel ballModel;
    private PowerBoxBallModel powerBoxBallModel;
    @BeforeEach
    public void setUp(){
        ballModel = mock(BallModel.class);
        powerBoxBallModel = mock(PowerBoxBallModel.class);
        command = new PowerBoxBallHitCommand(powerBoxBallModel, ballModel);
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        doNothing().when(powerBoxBallModel).applyPower(ballModel);
        command.execute();
        verify(powerBoxBallModel, times(1)).applyPower(ballModel);
        verifyNoMoreInteractions(powerBoxBallModel, ballModel);
    }
}


