package Pong.model.command.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.game.CourtController;
import Pong.controller.game.PlayController;
import Pong.model.command.menu.StartCommand;
import Pong.state.game.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class CreatePowerBoxCommandTest {

    private CreatePowerBoxCommand command;
    private PlayController playController;
    private CourtController courtController;
    @BeforeEach
    public void setUp(){
        playController = mock(PlayController.class);
        courtController = mock(CourtController.class);
        when(playController.getCourtController()).thenReturn(courtController);
        doNothing().when(courtController).createRandomElements();
        command =new CreatePowerBoxCommand(playController);
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        command.execute();
        verify(playController, times(1)).getCourtController();
        verify(courtController, times(1)).createRandomElements();
        verifyNoMoreInteractions(playController, courtController);
    }
}