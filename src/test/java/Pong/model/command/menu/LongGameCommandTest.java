package Pong.model.command.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.state.game.GameState;
import Pong.state.menu.GameLengthState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class LongGameCommandTest {
    private LongGameCommand command;
    private GUI gui;
    private Game game;
    @BeforeEach
    public void setUp(){
        game= mock(Game.class);
        command=new LongGameCommand(game);
        gui=mock(GUI.class);
    }
    @Test
    public void getTextTest(){
        assertEquals("Long game: 10 points winner", command.getText());
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        Mockito.when(game.getGUI()).thenReturn(gui);
        command.execute();
        verify(game,times(1)).setEndingResult(10);
        verify(game,times(1)).changeTerminalProperty();
        verify(game,times(1)).setState(any(GameState.class));
        verify(game, times(1)).getGUI();
        verifyNoMoreInteractions(game);
    }
}
