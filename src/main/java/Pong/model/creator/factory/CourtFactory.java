package Pong.model.creator.factory;

import Pong.model.CourtModel;
import Pong.model.elements.ElementModel;

import java.util.List;

public abstract class CourtFactory {
    CourtFactory(){}
    CourtModel courtModel;
    public CourtFactory(CourtModel courtModel){
        this.courtModel = courtModel;
    }
    public abstract void createElements();
}
