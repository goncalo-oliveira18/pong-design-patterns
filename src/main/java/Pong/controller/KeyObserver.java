package Pong.controller;

public interface KeyObserver {
    void keyPressed(); //vai receber GUI.ACTION UP or DOWN
    void moveUpOne(); //For Key W
    void moveDownOne(); // For Key S
    void moveUpTwo(); // For Key Arrow Up
    void moveDownTwo(); //For Key Arrow Down

}
