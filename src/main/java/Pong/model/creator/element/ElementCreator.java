package Pong.model.creator.element;

import java.util.List;

public abstract class ElementCreator<T> {
    public abstract void create(List<T> elementModelList);
}
