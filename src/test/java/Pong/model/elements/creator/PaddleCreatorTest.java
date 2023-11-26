package Pong.model.elements.creator;

import Pong.model.creator.element.BallCreator;
import Pong.model.creator.element.PaddleCreator;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaddleCreatorTest {
    private List<PaddleModel> paddleList;
    @Test
    public void createPaddleTest(){
        paddleList = new ArrayList<PaddleModel>();
        PaddleCreator paddleCreator = new PaddleCreator();
        paddleCreator.create(paddleList);
        assertEquals(2,paddleList.size());
        PaddleModel paddleModel1 = paddleList.get(0);
        PaddleModel paddleModel2=paddleList.get(1);
        assertEquals(0,paddleModel1.getPosition().getX());
        assertEquals(21,paddleModel1.getPosition().getY());
        assertEquals(166,paddleModel2.getPosition().getX());
        assertEquals(21,paddleModel2.getPosition().getY());

    }
}
