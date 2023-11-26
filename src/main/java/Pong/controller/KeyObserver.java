package Pong.controller;

import Pong.GUI.GUI;

public interface KeyObserver {
    void keyPressed(GUI.ACTION action); //vai receber GUI.ACTION UP or DOWN
    void moveUpOne(); //For Key W
    void moveDownOne(); // For Key S
    void moveUpTwo(); // For Key Arrow Up
    void moveDownTwo(); //For Key Arrow Down

}
