package Pong;

import Pong.model.Position;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;

public class Court {
    protected PaddleModel paddle1;
    private PaddleModel paddle2;
    private BallModel ball;
    private int width;
    private int height;
    static int PADDLE_HEIGHT=8;
    static int Paddle_WIDTH=4;
    static int BALL_DIAMETER=2;
    public Court(int width,int height){
        this.width=width;
        this.height=height;
        newPaddles();
        newBall();

    }
    //Getters used for testing
    public PaddleModel getPaddle1(){
        return paddle1;
    }
    public PaddleModel getPaddle2(){return paddle2;}
    public void setPaddle1(PaddleModel paddle1){
        this.paddle1=paddle1;
    }
    public void setPaddle2(PaddleModel paddle2){
        this.paddle2=paddle2;
    }
    public void newPaddles(){
        this.paddle1=new PaddleModel(0,(height/2)-(PADDLE_HEIGHT/2),Paddle_WIDTH,PADDLE_HEIGHT);
        this.paddle2=new PaddleModel(width-Paddle_WIDTH,(height/2)-(PADDLE_HEIGHT/2),Paddle_WIDTH,PADDLE_HEIGHT);
    }
    public void newBall(){
        this.ball=new BallModel((width/2)-(BALL_DIAMETER/2),(height/2)-(BALL_DIAMETER/2),BALL_DIAMETER);
    }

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
