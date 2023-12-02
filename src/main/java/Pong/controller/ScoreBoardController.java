package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.ScoreBoardModel;
import Pong.model.elements.PowerBoxModel;

public class ScoreBoardController extends Controller<CourtModel> implements BallObserver{
    private ScoreBoardModel scoreBoard;
    public ScoreBoardController(CourtModel model, ScoreBoardModel scoreBoard) {
        super(model);
        this.scoreBoard = scoreBoard;
    }

    @Override
    public void execute(Game game, GUI gui) {
    }

    @Override
    public void onBallHitRightSide() {
        scoreBoard.increaseScore1();
    }

    @Override
    public void onBallHitLeftSide() {
        scoreBoard.increaseScore2();
    }

    @Override
    public void onBallHitPaddle() {
    }

    @Override
    public void onBallHitPowerBox(PowerBoxModel powerBox) {

    }
}
