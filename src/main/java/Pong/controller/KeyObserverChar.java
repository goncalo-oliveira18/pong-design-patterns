package Pong.controller;

import com.googlecode.lanterna.input.KeyStroke;

public interface KeyObserverChar extends KeyObserver{
    @Override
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
            default:
                break;
        }
    }
    void moveUpOne(); //For Key W
    void moveDownOne(); // For Key S

}
