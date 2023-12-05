package Pong.model.game.elements.power;

import Pong.model.game.elements.ElementModel;

public interface PowerStrategy <T extends ElementModel>{
    void applyPower(T element);
}
