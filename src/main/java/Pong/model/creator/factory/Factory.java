package Pong.model.creator.factory;

import Pong.model.Model;

public abstract class Factory<T extends Model> {
    public Factory(){}
    public abstract T createModel();

}
