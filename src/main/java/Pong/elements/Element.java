package Pong.elements;

import Pong.Position;

public abstract class Element {
    protected Position position;
    int width, height;

    public Element(){
        position = new Position(0, 0);
        width = 0;
        height = 0;
    }
    public Element(int x, int y, int width, int height){
        position = new Position(x, y);
    }


}
