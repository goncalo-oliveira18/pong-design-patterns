package Pong.controller.creator;

import Pong.controller.elements.ElementController;

import java.util.List;

public abstract class ControllerCreator {
    public abstract List<ElementController> create();
}
