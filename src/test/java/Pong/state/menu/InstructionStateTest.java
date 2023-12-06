package Pong.state.menu;

import Pong.GUI.GUI;
import Pong.controller.menu.InstructionController;
import Pong.controller.menu.MainMenuController;
import Pong.model.menu.InstructionModel;
import Pong.model.menu.MainMenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class InstructionStateTest {
    private InstructionState instructionState;
    private GUI gui;
    InstructionModel model;
    @BeforeEach
    public void setUp(){
        gui = mock(GUI.class);
        model = mock(InstructionModel.class);
        instructionState = new InstructionState(model, gui);
    }

    @Test
    public void createControllerTest(){
        reset(gui);
        instructionState.createController(model);
        verify(gui, times(1)).addObserver((any(InstructionController.class)));
    }
}
