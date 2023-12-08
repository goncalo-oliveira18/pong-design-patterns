package Pong.model.command.game;

import Pong.controller.game.CourtController;
import Pong.controller.game.PlayController;
import Pong.controller.game.ScoreBoardController;
import Pong.model.game.ScoreBoardModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoMoreInteractions;

public class LeftScoreCommandTest {
    private LeftScoreCommand command;
    private ScoreBoardModel scoreBoardModel;
    @BeforeEach
    public void setUp(){
        scoreBoardModel = mock(ScoreBoardModel.class);
        command = new LeftScoreCommand(scoreBoardModel);
        doNothing().when(scoreBoardModel).increaseScore1();
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        command.execute();
        verify(scoreBoardModel, times(1)).increaseScore1();
        verifyNoMoreInteractions(scoreBoardModel);
    }
}
