package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.PlayModel;

public class PlayController extends Controller<PlayModel> {
    private CourtController courtController;
    private ScoreBoardController scoreBoardController;
    public PlayController(PlayModel model) {
        super(model);
        courtController = new CourtController(model.getCourtModel());
        scoreBoardController = new ScoreBoardController(model.getScoreBoardModel());
    }

    @Override
    public void execute(Game game, GUI gui) {
        courtController.execute(game, gui);
    }
}
