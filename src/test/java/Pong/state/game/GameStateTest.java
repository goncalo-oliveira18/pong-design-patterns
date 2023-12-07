package Pong.state.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.game.PlayController;
import Pong.model.game.PlayModel;
import Pong.view.game.PlayView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class GameStateTest {
    private GameState gameState;
    private GUI gui;
    private PlayController playController;
    private PlayView playView;
    private PlayModel playModel;
    @BeforeEach
    public void setUp(){
        playView=mock(PlayView.class);
        playController=mock(PlayController.class);
        gui=mock(GUI.class);
        playModel=mock(PlayModel.class);
        GameState game = new GameState(playModel,gui);
        gameState=spy(game);

    }
   /* @Test
    public void updateTest(){
        when(gameState.createController(playModel)).thenReturn(playController);
    }

    */

}
