package Pong.model.command.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.command.menu.StartCommand;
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

public class StartCommandTest {
    private StartCommand startCommand;
    private GUI gui;
    private Game game;
    @BeforeEach
    public void setUp(){
        game= mock(Game.class);
        startCommand=new StartCommand(game);
        gui=mock(GUI.class);
    }
    @Test
    public void getTextTest(){
        assertEquals("Start",startCommand.getText());
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        Mockito.when(game.getGUI()).thenReturn(gui);
        startCommand.execute();
        Mockito.verify(game,Mockito.times(1)).setState(any(GameLengthState.class));
        verify(game, times(1)).getGUI();
        verifyNoMoreInteractions(game);
    }
}
