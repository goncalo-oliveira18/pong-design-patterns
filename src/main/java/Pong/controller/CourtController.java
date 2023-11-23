package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.elements.*;
import Pong.model.CourtModel;
import Pong.view.CourtView;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    private BallController ballController;
    private PaddleController paddleController1;
    private PaddleController paddleController2;
    private PowerBoxController powerBoxController;
    public CourtController(CourtModel model, GUI gui) {//vai receber Gui para o MenuView
        super(model, gui);
        paddleController1 = createPaddleController1(model, gui);
        paddleController2=createPaddleController2(model, gui);
        ballController = createBallController(model, gui);
        powerBoxController = createPowerBoxController(model, gui);
    }
    private PaddleController createPaddleController1(CourtModel modelArg, GUI gui){
        return new PaddleController(modelArg, gui, modelArg.getPaddle1());
    }
    private PaddleController createPaddleController2(CourtModel modelArg, GUI gui){
        return new PaddleController(modelArg, gui, modelArg.getPaddle2());
    }
    private BallController createBallController(CourtModel modelArg, GUI gui){
        return new BallController(modelArg, gui);
    }
    private PowerBoxController createPowerBoxController(CourtModel modelArg, GUI gui){
        return new PowerBoxController(modelArg, gui);
    }
    @Override
    protected void setView(GUI gui){
        view = new CourtView(model, gui); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status

    @Override
    public void execute(Game game) {
        draw();
        paddleController1.execute(game);
        paddleController2.execute(game);
        ballController.execute(game);
        powerBoxController.execute(game);
    }

}
