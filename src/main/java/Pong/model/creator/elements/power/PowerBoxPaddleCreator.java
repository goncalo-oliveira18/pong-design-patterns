package Pong.model.creator.elements.power;

import Pong.MyRandom;
import Pong.model.game.CourtModel;
import Pong.model.creator.elements.ElementCreator;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import Pong.model.game.elements.power.PowerStrategy;

import java.util.List;

public class PowerBoxPaddleCreator extends ElementCreator<PowerBoxPaddleModel> {
    private PowerStrategy<PaddleModel> powerStrategy;
    private PowerStrategyCreator<PaddleModel> powerStrategyCreator;
    private final MyRandom random;
    private final int numberOfPowerBoxes = 3;

    public PowerBoxPaddleCreator(MyRandom random) {
        this.random = random;
        powerStrategyCreator = new PowerStrategyPaddleCreator();
    }

    @Override
    public void create(List<PowerBoxPaddleModel> powerBoxPaddleList) {
        for (int i = 1; i <= numberOfPowerBoxes; i++) {
            int randomX = random.nextInt(0, CourtModel.getCourtWidth());
            if (randomX < 15 || randomX > CourtModel.getCourtWidth() - 15) continue;
            if(randomX >= CourtModel.getCourtWidth()/ 2 - 4 && randomX <= CourtModel.getCourtWidth()/ 2 + 2) continue;
            int randomY = random.nextInt(0, CourtModel.getCourtHeight());
            if (randomY < 5 || randomY > CourtModel.getCourtHeight() - 5) continue;
            int option = random.nextInt(0, 2);
            powerStrategy = powerStrategyCreator.createPowerStrategy(option);
            powerBoxPaddleList.add(new PowerBoxPaddleModel(randomX, randomY, CourtModel.getPowerBoxWidth(), CourtModel.getPowerBoxHeight(), powerStrategy));
        }
    }
}

