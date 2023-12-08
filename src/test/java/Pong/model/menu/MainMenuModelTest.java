package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.MenuCommand;
import Pong.model.command.menu.ExitCommand;
import Pong.model.command.menu.InstructionsCommand;
import Pong.model.command.menu.StartCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class MainMenuModelTest {
    private MainMenuModel mainMenuModel;
    @BeforeEach
    public void setUp(){
        Game game = mock(Game.class);
        this.mainMenuModel =new MainMenuModel(game);
    }
    @Test
    public void getCurrentOption(){
        assertEquals(0, mainMenuModel.getCurrentOption());
    }
    @Test
    public void setNextOptionTest(){
        assertEquals(0, mainMenuModel.getCurrentOption());
        mainMenuModel.setNextOption();
        assertEquals(1, mainMenuModel.getCurrentOption());
        mainMenuModel.setNextOption();
        assertEquals(2, mainMenuModel.getCurrentOption());
        mainMenuModel.setNextOption();
        assertEquals(0, mainMenuModel.getCurrentOption());
    }
    @Test
    public void setPreviousOptionTest(){
        assertEquals(0, mainMenuModel.getCurrentOption());
        mainMenuModel.setPreviousOption();
        assertEquals(2, mainMenuModel.getCurrentOption());
        mainMenuModel.setPreviousOption();
        assertEquals(1, mainMenuModel.getCurrentOption());
        mainMenuModel.setPreviousOption();
        assertEquals(0, mainMenuModel.getCurrentOption());
    }
    @Test
    public void getOptionTest(){
        MenuCommand option = mainMenuModel.getOption(0);
        assertEquals("Start",option.getText());
        assertTrue(option instanceof StartCommand);
        option = mainMenuModel.getOption(1);
        assertEquals("Instructions",option.getText());
        assertTrue(option instanceof InstructionsCommand);
        option = mainMenuModel.getOption(2);
        assertEquals("Exit",option.getText());
        assertTrue(option instanceof ExitCommand);

    }

    @Test
    public void numOptionsTest(){
        assertEquals(3, mainMenuModel.getNumOptions());
    }


}
