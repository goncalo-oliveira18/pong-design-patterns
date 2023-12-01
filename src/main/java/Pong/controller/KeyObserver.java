package Pong.controller;

import Pong.Game;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public interface KeyObserver {

    //Temporary implementation!!
    default void keyPressed(KeyStroke key){
        switch(key.getKeyType()) {
            case Character:
                if (key.getCharacter().equals('s')) {
                    moveDownOne();
                } else if (key.getCharacter().equals('w')) {
                    moveUpOne();
                }
                break;
            case ArrowUp:
                moveUpTwo();
                break;
            case ArrowDown:
                moveDownTwo();
                break;
            case Enter:
                enterCase();
                break;
        }
    }
    void moveUpOne(); //For Key W
    void moveDownOne(); // For Key S
    void moveUpTwo(); // For Key Arrow Up
    void moveDownTwo(); //For Key Arrow Down
    void enterCase();

}
