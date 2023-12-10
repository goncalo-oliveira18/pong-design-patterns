package Pong.model.creator.factory;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import Pong.model.game.elements.power.PowerStrategy;
import net.jqwik.api.*;
import java.util.List;

class CourtRandomFactoryJqwik {
    /*

    @Property
    void testIsAvailable(
            @ForAll("powerBoxBallArbitrary") PowerBoxBallModel powerBox1,
            @ForAll("powerBoxBallListArbitrary") List<PowerBoxBallModel> powerBoxBallList,
            @ForAll("powerBoxPaddleListArbitrary") List<PowerBoxPaddleModel> powerBoxPaddleList)
     {
        CourtRandomFactory courtRandomFactory = new CourtRandomFactory(null);
//        boolean result = courtRandomFactory.isAvailable(powerBox1, powerBoxBallList, powerBoxPaddleList);
       // assert(result);
    }

    @Provide
    Arbitrary<PowerBoxPaddleModel> powerBoxPaddleArbitrary() {
        Arbitrary<PowerStrategy<PaddleModel>> powerStrategyArbitrary = Arbitraries.just(new SamplePowerStrategyPaddle());

        return Combinators.combine(
                Arbitraries.integers().between(0, 10),
                Arbitraries.integers(),
                Arbitraries.integers(),
                Arbitraries.integers(),
                powerStrategyArbitrary).as((x, y, widht, height, strategy) -> new PowerBoxPaddleModel(x, y, widht, height, strategy));

    }

    @Provide
    Arbitrary<PowerBoxBallModel> powerBoxBallArbitrary() {
        Arbitrary<PowerStrategy<BallModel>> powerStrategyArbitrary = Arbitraries.just(new SamplePowerStrategyBall());

        return Combinators.combine(
                Arbitraries.integers(),
                Arbitraries.integers(),
                Arbitraries.integers(),
                Arbitraries.integers(),
                powerStrategyArbitrary).as((x, y, widht, height, strategy) -> new PowerBoxBallModel(x, y, widht, height, strategy));

    }


    @Provide
    Arbitrary<List<PowerBoxPaddleModel>> powerBoxPaddleListArbitrary() {
        return powerBoxPaddleArbitrary().list().ofMinSize(0).ofMaxSize(CourtModel.getMaxNumberOfPowerBoxes() - 3);
    }

    @Provide
    Arbitrary<List<PowerBoxBallModel>> powerBoxBallListArbitrary() {
        return powerBoxBallArbitrary().list().ofMinSize(0).ofMaxSize(2);
    }

    public class SamplePowerStrategyBall implements PowerStrategy<BallModel> {

        @Override
        public void applyPower(BallModel element) {
            // Implement the power application logic for BallModel
        }
    }
    public class SamplePowerStrategyPaddle implements PowerStrategy<PaddleModel> {

        @Override
        public void applyPower(PaddleModel element) {
            // Implement the power application logic for BallModel
        }
    }
*/
}
