package Pong.state;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.KeyObserver;
import Pong.controller.MainMenuController;
import Pong.model.MainMenuModel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class MenuStateTest {
    private MenuState menuState;
    private GUI gui;
    MainMenuModel model;
    @BeforeEach
    public void setUp(){
        gui = mock(GUI.class);
        model = mock(MainMenuModel.class);
        menuState = new MenuState(model, gui);
    }

    @Test
    public void createControllerTest(){
        reset(gui);
        menuState.createController(model);
        verify(gui, times(1)).clear();
        verify(gui, times(1)).addObserver((any()));
    }
}
