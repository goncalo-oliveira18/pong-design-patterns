package Pong.model.creator.elements;

import java.util.List;

public abstract class ElementCreator<T> {
    public abstract void create(List<T> elementModelList);
}
