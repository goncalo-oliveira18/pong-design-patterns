package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.elements.BallController;
import Pong.controller.elements.ElementController;
import Pong.controller.elements.PaddleController;
import Pong.controller.elements.PowerBoxController;
import Pong.model.PlayModel;
import Pong.model.elements.power.PowerBoxBallModel;
import Pong.model.elements.power.PowerBoxPaddleModel;

import java.util.Arrays;
import java.util.List;

public class PlayController extends Controller<PlayModel> implements BallObserver {
    private CourtController courtController;
    private PaddleController paddleController;
    private BallController ballController;
    private PowerBoxController powerBoxController;
    private ScoreBoardController scoreBoardController;
    private GUI gui;
    public PlayController(PlayModel model, GUI gui) {
        super(model);
        this.gui = gui;
        createControllers();
    }

    private void createControllers(){
        paddleController = createPaddleController();
        powerBoxController = createPowerBoxController();
        ballController = createBallController();
        scoreBoardController = createScoreBoardController();
        ballController.addBallObserver(powerBoxController);
        ballController.addBallObserver(this);
        ballController.addBallObserver(scoreBoardController);
        courtController = createCourtController();

        gui.getObservers().clear();
        gui.addObserver(paddleController);
    }
    private CourtController createCourtController(){
        List<ElementController> controllerList = Arrays.asList(paddleController, powerBoxController, ballController);
        return new CourtController(model.getCourtModel(), controllerList);
    }
    private ScoreBoardController createScoreBoardController(){
        return new ScoreBoardController(model.getScoreBoardModel());
    }
    private PaddleController createPaddleController(){
        return new PaddleController(model.getCourtModel(), model.getCourtModel().getPaddles());
    }
    private BallController createBallController(){
        return new BallController(model.getCourtModel(), model.getCourtModel().getBalls());
    }
    private PowerBoxController createPowerBoxController(){
        return new PowerBoxController(model.getCourtModel(), model.getCourtModel().getPowerBoxesBall(), model.getCourtModel().getPowerBoxesPaddle());
    }
    @Override
    public void execute(Game game, GUI gui) {
        courtController.execute(game, gui);
        scoreBoardController.execute(game,gui);
    }

    @Override
    public void onBallHitLeftSide() {
        model.restartCourtModel();
        createControllers();
    }

    @Override
    public void onBallHitRightSide() {
        model.restartCourtModel();
        createControllers();
    }

    @Override
    public void onBallHitPaddle() {
        courtController.createRandomElements();
    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox) {
    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {

    }
}
