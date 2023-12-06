package Pong.model.command;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.state.menu.InstructionState;
import Pong.state.menu.WinnerState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;

public class WinnerCommandTest {
    private WinnerCommand winnerCommand;
    private GUI gui;
    private Game game;
    @BeforeEach
    public void setUp(){
        game= mock(Game.class);
        winnerCommand =new WinnerCommand(game,1);
        gui=mock(GUI.class);
    }
    @Test
    public void getTextTest(){
        assertEquals("", winnerCommand.getText());
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        Mockito.when(game.getGUI()).thenReturn(gui);
        winnerCommand.execute();
        Mockito.verify(game,Mockito.times(1)).changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
        Mockito.verify(game,Mockito.times(1)).setState(any(WinnerState.class));
    }
}
