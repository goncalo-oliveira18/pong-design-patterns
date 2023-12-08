package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class InstructionsModelTest {
    private InstructionModel instructiosModel;

    @BeforeEach
    public void setUp() {
        Game game = mock(Game.class);
        this.instructiosModel = new InstructionModel(game);
    }

    @Test
    public void getCurrentOption() {
        assertEquals(0, instructiosModel.getCurrentOption());
    }

    @Test
    public void setNextOptionTest() {
        assertEquals(0, instructiosModel.getCurrentOption());
        instructiosModel.setNextOption();
        assertEquals(0, instructiosModel.getCurrentOption());
        instructiosModel.setNextOption();
        assertEquals(0, instructiosModel.getCurrentOption());
    }

    @Test
    public void setPreviousOptionTest() {
        assertEquals(0, instructiosModel.getCurrentOption());
        instructiosModel.setPreviousOption();
        assertEquals(0, instructiosModel.getCurrentOption());
        instructiosModel.setPreviousOption();
        assertEquals(0, instructiosModel.getCurrentOption());
        instructiosModel.setPreviousOption();
        assertEquals(0, instructiosModel.getCurrentOption());
    }

    @Test
    public void getOptionTest() {
        MenuCommand option = instructiosModel.getOption(0);
        assertEquals("Return to Menu", option.getText());
        assertTrue(option instanceof ReturnMenuCommand);
    }


    @Test
    public void numOptionsTest() {
        assertEquals(1, instructiosModel.getNumOptions());
    }

}
