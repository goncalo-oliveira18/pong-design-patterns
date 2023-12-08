package Pong.model.command.game;

import Pong.controller.game.CourtController;
import Pong.controller.game.PlayController;
import Pong.model.game.elements.BallModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoMoreInteractions;

public class InvertBallDirCommandTest{
    private InvertBallDirCommand command;
    private BallModel ballModel;
    @BeforeEach
    public void setUp(){
        ballModel = mock(BallModel.class);
        command =new InvertBallDirCommand(ballModel);
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        when(ballModel.getXDirection()).thenReturn(1);
        command.execute();
        verify(ballModel, times(1)).getXDirection();
        verify(ballModel, times(1)).setXDirection(-1);
        verifyNoMoreInteractions(ballModel);
        reset(ballModel);

        when(ballModel.getXDirection()).thenReturn(-1);
        command.execute();
        verify(ballModel, times(1)).getXDirection();
        verify(ballModel, times(1)).setXDirection(1);
        verifyNoMoreInteractions(ballModel);
    }
}

