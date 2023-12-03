package Pong.model.elements.power;

import Pong.model.elements.ElementModel;

public interface PowerStrategy <T extends ElementModel>{
    void applyPower(T element);
}
