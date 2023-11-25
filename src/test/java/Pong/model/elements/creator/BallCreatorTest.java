package Pong.model.elements.creator;

import Pong.model.creator.element.BallCreator;
import Pong.model.elements.BallModel;
import Pong.model.elements.PowerBoxModel;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

public class BallCreatorTest {
    private List<BallModel> ballList;
    @Test
    public void createBallTest(){
        ballList = new ArrayList<BallModel>();
        BallCreator ballCreator = new BallCreator();
        ballCreator.create(ballList);
        assertEquals(1,ballList.size());
        BallModel ball = ballList.get(0);
        assertEquals(84,ball.getPosition().getX());
        assertEquals(24,ball.getPosition().getY());

    }
}
