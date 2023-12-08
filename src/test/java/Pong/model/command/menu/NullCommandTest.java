package Pong.model.command.menu;

import Pong.model.command.menu.NullCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
