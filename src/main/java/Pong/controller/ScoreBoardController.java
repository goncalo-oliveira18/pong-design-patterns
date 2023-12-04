package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.ScoreBoardModel;
import Pong.model.WinnerModel;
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
        if (model.getScore1()==7){
            try{
                game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
            }catch(IOException e){
            }catch (FontFormatException e){
            }
            game.setState(new WinnerState(new WinnerModel(game), game.getGUI(),1));
        }
        if (model.getScore2()==7) {
            try{
                game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
            }catch(IOException e){
            }catch (FontFormatException e){
            }
            game.setState(new WinnerState(new WinnerModel(game), game.getGUI(), 2));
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
