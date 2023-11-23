package Pong.controller;

public interface KeyObserver {
    void keyPressed(); //vai receber GUI.ACTION UP or DOWN
    void moveUp(); //também vai receber GUI.ACTION
    void moveDown(); //também vai receber GUI.ACTION

}
