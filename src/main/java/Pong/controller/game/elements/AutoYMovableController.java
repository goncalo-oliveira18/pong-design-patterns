package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.AutoYMovableModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.Position;

import java.util.List;


public interface AutoYMovableController<T extends AutoYMovableModel> {

    public void move();
    public void checkYColisions(T element);


}
