package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class WinnerModelTest {
    private WinnerModel winnerModel;
    @BeforeEach
    public void setUp(){
        Game game = mock(Game.class);
        this.winnerModel =new WinnerModel(game);
    }
    @Test
    public void getCurrentOption(){
        assertEquals(0, winnerModel.getCurrentOption());
    }
    @Test
    public void setNextOptionTest(){
        assertEquals(0, winnerModel.getCurrentOption());
        winnerModel.setNextOption();
        assertEquals(1, winnerModel.getCurrentOption());
        winnerModel.setNextOption();
        assertEquals(0, winnerModel.getCurrentOption());
        winnerModel.setNextOption();
        assertEquals(1, winnerModel.getCurrentOption());
    }
    @Test
    public void setPreviousOptionTest(){
        assertEquals(0, winnerModel.getCurrentOption());
        winnerModel.setPreviousOption();
        assertEquals(1, winnerModel.getCurrentOption());
        winnerModel.setPreviousOption();
        assertEquals(0, winnerModel.getCurrentOption());
        winnerModel.setPreviousOption();
        assertEquals(1, winnerModel.getCurrentOption());
    }
    @Test
    public void getOptionTest(){
        MenuCommand option = winnerModel.getOption(0);
        assertEquals("Play Again",option.getText());
        assertTrue(option instanceof PlayAgainCommand);
        option = winnerModel.getOption(1);
        assertEquals("Return to Menu",option.getText());
        assertTrue(option instanceof ReturnMenuCommand);


    }

    @Test
    public void numOptionsTest(){
        assertEquals(2, winnerModel.getNumOptions());
    }
}
