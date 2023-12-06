package Pong.state.menu;

import Pong.GUI.GUI;
import Pong.controller.menu.MainMenuController;
import Pong.controller.menu.WinnerController;
import Pong.model.menu.MainMenuModel;
import Pong.model.menu.WinnerModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class WinnerStateTest {
    private WinnerState winnerState;
    private GUI gui;
    WinnerModel model;
    @BeforeEach
    public void setUp(){
        gui = mock(GUI.class);
        model = mock(WinnerModel.class);
        winnerState = new WinnerState(model, gui,1);
    }

    @Test
    public void createControllerTest(){
        reset(gui);
        winnerState.createController(model);
        verify(gui, times(1)).clear();
        verify(gui, times(1)).addObserver((any(WinnerController.class)));
    }
}
