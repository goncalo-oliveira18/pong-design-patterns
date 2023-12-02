package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.BallObserver;
import Pong.controller.KeyObserver;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.PaddleModel;
import Pong.model.elements.PowerBoxBallModel;

import java.util.List;

public class PaddleController extends ElementController implements KeyObserver, BallObserver {
    private List<PaddleModel> paddleModelList;

    public PaddleController(CourtModel model, List<PaddleModel> paddleModelList) {
        super(model);
        this.paddleModelList = paddleModelList;
    }

    @Override
    public void execute(Game game, GUI gui) {
        //Temporary (inefficient):
        gui.addObserver(this);

    }

    public void movePaddle(Position position, PaddleModel paddle) {
        if (canPaddleMove(position)) {
            paddle.setPosition(position);
        }
    }

    public boolean canPaddleMove(Position position) {
        if (position.getY()  < 0) {
            return false;
        }
        else if (position.getY() > CourtModel.getCourtHeight() - CourtModel.getPaddleHeight()) {
            return false;
        }
        return true;
    }


    @Override
    public void moveUpOne() {
        for(PaddleModel paddle : paddleModelList) {
            Position pos = paddle.moveUpOne();
            movePaddle(pos, paddle);
        }
    }
    @Override
    public void moveUpTwo() {
        for(PaddleModel paddle : paddleModelList) {
            Position pos = paddle.moveUpTwo();
            movePaddle(pos, paddle);
        }
    }
    @Override
    public void moveDownOne() {
        for(PaddleModel paddle : paddleModelList) {
            Position pos = paddle.moveDownOne();
            movePaddle(pos, paddle);
        }
    }
    @Override
    public void moveDownTwo() {
        for(PaddleModel paddle : paddleModelList) {
            Position pos = paddle.moveDownTwo();
            movePaddle(pos, paddle);
        }
    }

    @Override
    public void enterCase() {

    }

    @Override
    public void onBallHitLeftSide() {
    }

    @Override
    public void onBallHitRightSide() {
    }

    @Override
    public void onBallHitPaddle() {

    }

    @Override
    public void onBallHitPowerBox(PowerBoxBallModel powerBox, PaddleModel paddle) {
    }
}
