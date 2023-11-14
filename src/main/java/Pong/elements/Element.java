package Pong.elements;
import com.googlecode.lanterna.graphics.TextGraphics;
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
    public Position getPosition() {
        return position;
    }
    public void setPosition(Position position) {
        this.position = position;
    }
    public abstract void draw(TextGraphics graphics);

    public boolean collision(Element two){
        int oneX = position.getX();
        int oneY = position.getY();
        int oneW = width;
        int oneH = oneY + height;
        int twoX = two.position.getX();
        int twoY = two.position.getY();
        int twoW = twoX + width;
        int twoH = twoY + height;

        if(oneW <= twoX || twoW <= oneX) return true;
        if(oneH <= twoY || twoH <= oneY) return true;
        return false;
    }

}
