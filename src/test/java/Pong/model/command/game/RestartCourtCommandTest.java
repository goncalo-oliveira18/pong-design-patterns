package Pong.model.command.game;

import Pong.model.game.PlayModel;
import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;

public class RestartCourtCommandTest {
    private RestartCourtCommand command;
    private PlayModel playModel;
    @BeforeEach
    public void setUp(){
        playModel = mock(PlayModel.class);
        command = new RestartCourtCommand(playModel);
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        doNothing().when(playModel).restartCourtModel();
        command.execute();
        verify(playModel, times(1)).restartCourtModel();
        verifyNoMoreInteractions(playModel);
    }
}


