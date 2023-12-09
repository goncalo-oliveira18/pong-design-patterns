package Pong.model.menu;

import Pong.Game;
import Pong.model.command.menu.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class GameLengthMenuModelTest {
    private GameLengthMenuModel model;
    @BeforeEach
    public void setUp(){
        Game game = mock(Game.class);
        this.model =new GameLengthMenuModel(game);
    }
    @Test
    public void getCurrentOption(){
        assertEquals(0, model.getCurrentOption());
    }
    @Test
    public void setNextOptionTest(){
        assertEquals(0, model.getCurrentOption());
        model.setNextOption();
        assertEquals(1, model.getCurrentOption());
        model.setNextOption();
        assertEquals(2, model.getCurrentOption());
        model.setNextOption();
        assertEquals(0, model.getCurrentOption());
    }
    @Test
    public void setPreviousOptionTest(){
        assertEquals(0, model.getCurrentOption());
        model.setPreviousOption();
        assertEquals(2, model.getCurrentOption());
        model.setPreviousOption();
        assertEquals(1, model.getCurrentOption());
        model.setPreviousOption();
        assertEquals(0, model.getCurrentOption());
    }
    @Test
    public void getOptionTest(){
        MenuCommand option = model.getOption(0);
        assertEquals("Short game: 3 points winner",option.getText());
        assertTrue(option instanceof ShortGameCommand);
        option = model.getOption(1);
        assertEquals("Medium game: 5 points winner",option.getText());
        assertTrue(option instanceof MediumGameCommand);
        option = model.getOption(2);
        assertEquals("Long game: 10 points winner",option.getText());
        assertTrue(option instanceof LongGameCommand);

    }

    @Test
    public void numOptionsTest(){
        assertEquals(3, model.getNumOptions());
    }


}
