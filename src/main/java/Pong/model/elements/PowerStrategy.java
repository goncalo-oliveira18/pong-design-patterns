package Pong.model.elements;

public interface PowerStrategy <T extends ElementModel>{
    void applyPower(T element);
}
