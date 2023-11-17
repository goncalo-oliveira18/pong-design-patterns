package Pong.model;

import Pong.Court;
import Pong.elements.Ball;
import Pong.elements.Paddle;

public class CourtModel {
    private Paddle paddle1;
    private Paddle paddle2;
    private Ball ball;
    static int PADDLE_HEIGHT=8;
    static int Paddle_WIDTH=4;
    static int BALL_DIAMETER=2;
    static int GAME_HEIGHT=50;
    static int GAME_WIDTH=170;

    public CourtModel(){
        newPaddles();
        newBall();
    }
    public void newPaddles(){
        this.paddle1=new Paddle(0,(GAME_HEIGHT/2)-(PADDLE_HEIGHT/2),Paddle_WIDTH,PADDLE_HEIGHT);
        this.paddle2=new Paddle(GAME_WIDTH-Paddle_WIDTH,(GAME_HEIGHT/2)-(PADDLE_HEIGHT/2),Paddle_WIDTH,PADDLE_HEIGHT);
    }
    public void newBall(){
        this.ball=new Ball((GAME_WIDTH/2)-(BALL_DIAMETER/2),(GAME_HEIGHT/2)-(BALL_DIAMETER/2),BALL_DIAMETER);
    }

}
