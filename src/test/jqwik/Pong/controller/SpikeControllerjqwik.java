package Pong.controller;

import Pong.controller.game.elements.BallController;
import Pong.controller.game.elements.SpikeController;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.SpikeModel;
import net.jqwik.api.*;
import net.jqwik.api.lifecycle.BeforeProperty;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpikeControllerjqwik {
    private SpikeController spikeController;
    @Mock
    private CourtModel model;
    @Mock
    private SpikeModel spikeModel1;
    @Mock
    private SpikeModel spikeModel2;
    @Mock
    private SpikeModel spikeModel3;
    @BeforeProperty
    void setup() {
        MockitoAnnotations.openMocks(this);
        spikeController = new SpikeController(model, Arrays.asList(spikeModel1, spikeModel2, spikeModel3));
    }

    @Property
    void checkSpikeUpperCollisions1(@ForAll("UpperCollisionSpikes") SpikeModel spike){
        spike.setYDirection(-1);
        spikeController.checkYColisions(spike);
        assertEquals(1, spike.getYDirection());
    }
    @Property
    void checkSpikeUpperCollisions2(@ForAll("UpperCollisionSpikes") SpikeModel spike){
        spike.setYDirection(1);
        spikeController.checkYColisions(spike);
        assertEquals(-1, spike.getYDirection());
    }
    @Property
    void checkSpikeLowerCollisions1(@ForAll("LowerCollisionSpikes") SpikeModel spike){
        spike.setYDirection(-1);
        spikeController.checkYColisions(spike);
        assertEquals(1, spike.getYDirection());
    }
    @Property
    void checkSpikeLowerCollisions2(@ForAll("LowerCollisionSpikes") SpikeModel spike){
        spike.setYDirection(1);
        spikeController.checkYColisions(spike);
        assertEquals(-1, spike.getYDirection());
    }

    @Property
    void checkSpikeNoCollisions1(@ForAll("NoCollisionSpikes") SpikeModel spike){
        spike.setYDirection(1);
        spikeController.checkYColisions(spike);
        assertEquals(1, spike.getYDirection());
    }
    @Property
    void checkSpikeNoCollisions2(@ForAll("NoCollisionSpikes") SpikeModel spike){
        spike.setYDirection(-1);
        spikeController.checkYColisions(spike);
        assertEquals(-1, spike.getYDirection());
    }

    @Provide
    Arbitrary<SpikeModel> UpperCollisionSpikes(){
        return Combinators.combine(
                Arbitraries.integers().greaterOrEqual(0),
                Arbitraries.integers().lessOrEqual(0)).as((x, y) -> new SpikeModel(x, y, CourtModel.getSpikeWidth(), CourtModel.getSpikeHeight()));
    }

    @Provide
    Arbitrary<SpikeModel> LowerCollisionSpikes(){
        return Combinators.combine(
                Arbitraries.integers().greaterOrEqual(0),
                Arbitraries.integers().greaterOrEqual(CourtModel.getCourtHeight()-CourtModel.getSpikeHeight())).as((x, y) -> new SpikeModel(x, y, CourtModel.getSpikeWidth(), CourtModel.getSpikeHeight()));
    }

    @Provide
    Arbitrary<SpikeModel> NoCollisionSpikes(){
        return Combinators.combine(
                Arbitraries.integers().greaterOrEqual(0),
                Arbitraries.integers().between(1, CourtModel.getCourtHeight()-CourtModel.getSpikeHeight() - 1)).as((x, y) -> new SpikeModel(x, y, CourtModel.getSpikeWidth(), CourtModel.getSpikeHeight()));
    }
}
