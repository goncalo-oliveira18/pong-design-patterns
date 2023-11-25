package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.elements.*;
import Pong.model.CourtModel;
import Pong.view.CourtView;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    private BallController ballController;
    private PaddleController paddleController;
    private PowerBoxController powerBoxController;
    public CourtController(CourtModel model, GUI gui) {//vai receber Gui para o MenuView
        super(model, gui);
        paddleController = createPaddleController(model, gui);
        ballController = createBallController(model, gui);
        powerBoxController = createPowerBoxController(model, gui);
    }
    private PaddleController createPaddleController(CourtModel modelArg, GUI gui){
        return new PaddleController(modelArg, gui, modelArg.getPaddles());
    }
    private BallController createBallController(CourtModel modelArg, GUI gui){
        return new BallController(modelArg, gui, modelArg.getBalls());
    }
    private PowerBoxController createPowerBoxController(CourtModel modelArg, GUI gui){
        return new PowerBoxController(modelArg, gui, modelArg.getPowerBoxes());
    }
    @Override
    protected void setView(GUI gui){
        view = new CourtView(model, gui); //vai passar Gui
    }

    @Override
    public void execute(Game game) {
        draw();
        paddleController.execute(game);
        ballController.execute(game);
        powerBoxController.execute(game);
    }

}
