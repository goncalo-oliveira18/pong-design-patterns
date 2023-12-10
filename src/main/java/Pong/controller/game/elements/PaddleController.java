package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.KeyObserverChar;
import Pong.controller.game.ScoreBoardController;
import Pong.model.command.menu.MenuCommand;
import Pong.model.command.menu.ReturnMenuCommand;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.PaddleModel;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

import static Pong.Game.logger;
import static java.util.logging.Level.INFO;

public class  PaddleController extends ElementController implements KeyObserverChar {
    private List<PaddleModel> paddleModelList;
    private boolean exit = false;

    public PaddleController(CourtModel model, List<PaddleModel> paddleModelList) {
        super(model);
        this.paddleModelList = paddleModelList;
    }

    @Override
    public void execute(Game game, GUI gui) {
        if(exit){
            MenuCommand exit = new ReturnMenuCommand(game);
            try {
                exit.execute();
            } catch (IOException | FontFormatException e) {
                logger.log(INFO, "something has gone terribly wrong", e);
            }
        }
    }

    public void movePaddle(Position position, PaddleModel paddle) {
        if (canPaddleMove(position, paddle.getHeight())) {
            paddle.setPosition(position);
        }
    }

    public boolean canPaddleMove(Position position, int paddleHeight) {
        if (position.getY()  < 0) {
            return false;
        }
        else if (position.getY() > CourtModel.getCourtHeight() - paddleHeight) {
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
        exit=true;
    }

}
