package Pong.model.menu;

import Pong.Game;
import Pong.model.command.Command;
import Pong.model.command.ExitCommand;
import Pong.model.command.InstructionsCommand;
import Pong.model.command.StartCommand;
import Pong.model.menu.MainMenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class MenuModelTest {
    private MainMenuModel menuModel;
    @BeforeEach
    public void setUp(){
        Game game = mock(Game.class);
        this.menuModel=new MainMenuModel(game);
    }
    @Test
    public void getCurrentOption(){
        assertEquals(0,menuModel.getCurrentOption());
    }
    @Test
    public void setNextOptionTest(){
        assertEquals(0,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(1,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(2,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(0,menuModel.getCurrentOption());
    }
    @Test
    public void setPreviousOptionTest(){
        assertEquals(0,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(2,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(1,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(0,menuModel.getCurrentOption());
    }
    @Test
    public void getOptionTest(){
        Command option = menuModel.getOption(0);
        assertEquals("Start",option.getText());
        assertTrue(option instanceof StartCommand);
        option = menuModel.getOption(1);
        assertEquals("Instructions",option.getText());
        assertTrue(option instanceof InstructionsCommand);
        option = menuModel.getOption(2);
        assertEquals("Exit",option.getText());
        assertTrue(option instanceof ExitCommand);

    }
    @Test
    public void selectStart_ExitTest(){
        boolean start;
        boolean instructions;
        boolean exit;
        start = menuModel.selectedStart();
        instructions = menuModel.selectedInstructions();
        exit = menuModel.selectedExit();
        assertTrue(start);
        assertFalse(instructions);
        assertFalse(exit);

        menuModel.setNextOption();
        start=menuModel.selectedStart();
        instructions = menuModel.selectedInstructions();
        exit = menuModel.selectedExit();
        assertFalse(start);
        assertTrue(instructions);
        assertFalse(exit);

        menuModel.setNextOption();
        start=menuModel.selectedStart();
        instructions = menuModel.selectedInstructions();
        exit = menuModel.selectedExit();
        assertFalse(start);
        assertFalse(instructions);
        assertTrue(exit);
    }
    @Test
    public void numOptionsTest(){
        assertEquals(3,menuModel.getNumOptions());
    }


}
