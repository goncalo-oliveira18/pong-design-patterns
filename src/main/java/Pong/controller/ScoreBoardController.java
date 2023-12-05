package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreBoardModel;
import Pong.model.WinnerModel;
import Pong.model.command.Command;
import Pong.model.command.WinnerCommand;
import Pong.model.elements.power.PowerBoxBallModel;
import Pong.model.elements.power.PowerBoxPaddleModel;
import Pong.state.WinnerState;

import java.awt.*;
import java.io.IOException;

public class ScoreBoardController extends Controller<ScoreBoardModel> implements BallObserver{
    public ScoreBoardController(ScoreBoardModel scoreBoard) {
        super(scoreBoard);
    }

    @Override
    public void execute(Game game, GUI gui) {
        if (model.getScore1()== Game.ENDING_RESULT || model.getScore2() == Game.ENDING_RESULT) {
            int winner = model.getScore1() == Game.ENDING_RESULT ? 1 : 2;
            System.out.println(winner);
            Command winnerCommand = new WinnerCommand(game, winner);
            try {
                winnerCommand.execute();
            } catch (IOException e) {
            } catch (FontFormatException e) {
            }
        }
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
