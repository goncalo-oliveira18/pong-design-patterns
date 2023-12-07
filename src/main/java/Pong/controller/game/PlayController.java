package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.game.ScoreBoardController;
import Pong.controller.game.elements.BallController;
import Pong.controller.game.elements.ElementController;
import Pong.controller.game.elements.PaddleController;
import Pong.controller.game.elements.PowerBoxController;
import Pong.model.game.PlayModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.util.ArrayList;
import java.util.List;

public class PlayController extends Controller<PlayModel> implements CollisionObserver {
    private CourtController courtController;
    private ScoreBoardController scoreBoardController;
    List<ElementController> controllerList;
    private CollisionDetector collisionDetector;
    private CollisionHandler collisionHandler;
    private GUI gui;
    public PlayController(PlayModel model, GUI gui) {
        super(model);
        controllerList = new ArrayList<>();
        this.gui = gui;
        createControllers();
    }

    private void createControllers(){
        scoreBoardController = createScoreBoardController();
        PaddleController paddleController = createPaddleController();
        PowerBoxController powerBoxController = createPowerBoxController();
        BallController ballController = createBallController();

        controllerList.add(paddleController);
        controllerList.add(powerBoxController);
        controllerList.add(ballController);
        courtController = createCourtController();

        collisionHandler = new CollisionHandler(ballController, powerBoxController, scoreBoardController, this);
        collisionDetector = new CollisionDetector(model.getCourtModel(), collisionHandler);

        collisionDetector.getObservers().clear();
        collisionDetector.addCollisionObserver(powerBoxController);
        collisionDetector.addCollisionObserver(scoreBoardController);
        collisionDetector.addCollisionObserver(this);
        gui.getObservers().clear();
        gui.addObserver(paddleController);
    }
    private CourtController createCourtController(){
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
    public CourtController getCourtController(){return courtController;}
    public ScoreBoardController getScoreBoardController(){return scoreBoardController;}
    @Override
    public void execute(Game game, GUI gui) {
        collisionDetector.checkBallColisions();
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
    public void onBallHitPaddle(BallModel ball, PaddleModel paddle) {
        courtController.createRandomElements();
    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox, BallModel ball) {
    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {

    }
}
