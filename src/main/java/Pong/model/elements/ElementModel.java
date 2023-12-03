package Pong.model.elements;
import Pong.model.Model;
import Pong.model.Position;

public abstract class ElementModel extends Model {
    protected Position position;
    protected int width, height;


    public ElementModel(int x, int y, int width, int height){
        position = new Position(x, y);
        this.width = width;
        this.height = height;
    }

    public int getWidth(){return width;}
    public int getHeight(){return height;}
    public void setWidth(int width){this.width = width;}
    public void setHeight(int height){this.height = height;}
    public Position getPosition() {
        return position;
    }
    public void setPosition(Position position) {
        this.position = position;
    }


    public boolean collision(ElementModel two){
        int oneX = position.getX();
        int oneY = position.getY();
        int oneW = oneX + width;
        int oneH = oneY + height;
        int twoX = two.position.getX();
        int twoY = two.position.getY();
        int twoW = twoX + two.width;
        int twoH = twoY + two.height;
        if(oneW < twoX || twoW < oneX) return false;
        if(oneH < twoY || twoH < oneY) return false;
        return true;
    }

}
