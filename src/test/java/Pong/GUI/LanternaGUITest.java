package Pong.GUI;

import Pong.controller.KeyObserver;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class LanternaGUITest {
    private LanternaGUI gui;
    @BeforeEach
    public void setUp(){
        Screen screen = mock(Screen.class);
        gui = new LanternaGUI(screen);
    }

    @Test
    public void testNotifyObservers() {
        KeyObserver keyObserver1 = mock(KeyObserver.class);
        gui.addObserver(keyObserver1);
        KeyObserver keyObserver2 = mock(KeyObserver.class);
        gui.addObserver(keyObserver2);
        KeyObserver keyObserver3 = mock(KeyObserver.class);
        gui.addObserver(keyObserver3);
        KeyStroke keyStroke = mock(KeyStroke.class);
        gui.notifyObservers(keyStroke);

        verify(keyObserver1).keyPressed(keyStroke);
        verifyNoMoreInteractions(keyObserver1);
        verify(keyObserver2).keyPressed(keyStroke);
        verifyNoMoreInteractions(keyObserver2);
        verify(keyObserver3).keyPressed(keyStroke);
        verifyNoMoreInteractions(keyObserver3);
    }
    
}
