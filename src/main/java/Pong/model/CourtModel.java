package Pong.model;

import Pong.Court;
import Pong.Position;
import Pong.elements.Ball;
import Pong.elements.Paddle;

public class CourtModel extends Model{
    private Paddle paddle1;
    private Paddle paddle2;
    private Ball ball;
    static int PADDLE_HEIGHT=8;
    static int Paddle_WIDTH=4;
    static int BALL_DIAMETER=2;
    private int width;
    private int height;


    public CourtModel(int width,int height){
        this.width=width;
        this.height=height;
        newPaddles();
        newBall();
    }
    public void newPaddles(){
        this.paddle1=new Paddle(0,(height/2)-(PADDLE_HEIGHT/2),Paddle_WIDTH,PADDLE_HEIGHT);
        this.paddle2=new Paddle(width-Paddle_WIDTH,(height/2)-(PADDLE_HEIGHT/2),Paddle_WIDTH,PADDLE_HEIGHT);
    }
    public void newBall(){
        this.ball=new Ball((width/2)-(BALL_DIAMETER/2),(height/2)-(BALL_DIAMETER/2),BALL_DIAMETER);
    }
    public Paddle getPaddle1(){
        return paddle1;
    }
    public Paddle getPaddle2(){return paddle2;}
    public Ball getBall(){return ball;}
    public boolean canPaddleMove(Position position) {
        if (position.getY()  < 0) {
            return false;
        }

        else if (position.getY() > height-PADDLE_HEIGHT) {
            return false;
        }
        return true;
    }
    public void movePaddle(Position position, int player) {
        if (player == 1) {
            if (canPaddleMove(position)) {
                getPaddle1().setPosition(position);
            }
        } else if (player == 2) {
            if (canPaddleMove(position)) {
                getPaddle2().setPosition(position);
            }

        }
    }

}
