package Pong.model.creator;

public abstract class ElementCreator<T> {
    public abstract T create(int x, int y, int width, int height);
}
