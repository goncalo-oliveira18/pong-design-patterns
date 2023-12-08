package Pong.model.command.menu;

import Pong.Game;
import Pong.model.command.menu.ExitCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class ExitCommandTest {
    private ExitCommand exitCommand;
    private Game game;
    @BeforeEach
    public void setUp(){
        game= mock(Game.class);
        exitCommand=new ExitCommand(game);
    }
    @Test
    public void getTextTest(){
        assertEquals("Exit",exitCommand.getText());
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        exitCommand.execute();
        Mockito.verify(game,Mockito.times(1)).setState(null);
    }

}
