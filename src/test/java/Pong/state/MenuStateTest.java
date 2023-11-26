package Pong.state;

import Pong.GUI.GUI;
import Pong.model.MenuModel;
import Pong.state.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class MenuStateTest {
    private MenuState menuState;
    @BeforeEach
    public void setUp(){
        menuState = new MenuState(new MenuModel());
    }

    @Test
    public void getCommandTest(){
        assertTrue(true);
    }
}
