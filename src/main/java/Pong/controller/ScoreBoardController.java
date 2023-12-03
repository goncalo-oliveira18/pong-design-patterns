package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreBoardModel;
import Pong.model.elements.power.PowerBoxBallModel;
import Pong.model.elements.power.PowerBoxPaddleModel;

public class ScoreBoardController extends Controller<ScoreBoardModel> implements BallObserver{
    public ScoreBoardController(ScoreBoardModel scoreBoard) {
        super(scoreBoard);
    }

    @Override
    public void execute(Game game, GUI gui) {
    }

    @Override
    public void onBallHitRightSide() {
        model.increaseScore1();
    }

    @Override
    public void onBallHitLeftSide() {
        model.increaseScore2();
    }

    @Override
    public void onBallHitPaddle() {
    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox) {

    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {

    }
}
