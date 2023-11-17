package Pong.model;

import Pong.Court;
import Pong.Scoreboard;
import Pong.elements.Ball;
import Pong.elements.Paddle;
import Pong.state.GameState;

public class GameModel {
    private GameState gameState;
    private Paddle paddle1;
    private Paddle paddle2;
    private Ball ball;
    private Scoreboard scoreboard;
    public GameModel(){
        this.gameState = GameState.MENU;
        //this.court = new Court(width , height);
    }

    public void updateGameState(){}

}
