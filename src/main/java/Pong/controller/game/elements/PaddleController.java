package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.KeyObserver;
import Pong.model.game.CourtModel;
import Pong.model.menu.MenuModel;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.PaddleModel;
import Pong.state.MenuState;

import java.awt.*;
import java.io.IOException;
import java.util.List;

public class PaddleController extends ElementController implements KeyObserver {
    private List<PaddleModel> paddleModelList;
    private boolean exit = false;

    public PaddleController(CourtModel model, List<PaddleModel> paddleModelList) {
        super(model);
        this.paddleModelList = paddleModelList;
    }

    @Override
    public void execute(Game game, GUI gui) {
        if(exit){
            try{
                game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
            }catch(IOException e){
            }catch (FontFormatException e){
            }
            game.setState(new MenuState(new MenuModel(), game.getGUI()));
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
