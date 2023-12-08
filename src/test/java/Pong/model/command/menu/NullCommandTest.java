package Pong.model.command.menu;

import Pong.model.command.menu.NullCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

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
    @Test
    public void executeTest() throws IOException, FontFormatException {
        NullCommand nullCommandSpy = spy(nullCommand);
        nullCommandSpy.execute();
        verify(nullCommandSpy, times(1)).execute();
        verifyNoMoreInteractions(nullCommandSpy);
    }
}
