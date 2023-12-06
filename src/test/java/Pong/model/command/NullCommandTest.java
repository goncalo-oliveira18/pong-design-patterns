package Pong.model.command;

import Pong.Game;
import Pong.model.menu.InstructionModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class NullCommandTest {
    private NullCommand nullCommand;
    @BeforeEach
    public void setUp(){
        nullCommand=new NullCommand();
    }
    @Test
    public void getTextTest(){
        assertEquals("",nullCommand.getText());
    }
}
