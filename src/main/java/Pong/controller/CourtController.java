package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.elements.*;
import Pong.model.CourtModel;
import Pong.model.ScoreBoardModel;
import Pong.model.creator.factory.DefaultCourtFactory;
import Pong.model.elements.PowerBoxModel;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    private BallController ballController;
    private PaddleController paddleController;
    private PowerBoxController powerBoxController;
    private ScoreBoardController scoreBoardController;
    public CourtController(CourtModel model) {
        super(model);
        paddleController = createPaddleController(model);
        ballController = createBallController(model);
        powerBoxController = createPowerBoxController(model);

        ballController.addBallObserver(powerBoxController);
    }
    private PaddleController createPaddleController(CourtModel modelArg){
        return new PaddleController(modelArg, modelArg.getPaddles());
    }
    private BallController createBallController(CourtModel modelArg){
        return new BallController(modelArg, modelArg.getBalls());
    }
    private PowerBoxController createPowerBoxController(CourtModel modelArg){
        return new PowerBoxController(modelArg, modelArg.getPowerBoxes());
    }


    @Override
    public void execute(Game game, GUI gui) {
        paddleController.execute(game, gui);
        ballController.execute(game, gui);
        powerBoxController.execute(game, gui);
    }

}
