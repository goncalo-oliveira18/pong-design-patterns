package Pong.model.creator.elements;
import Pong.model.game.elements.PaddleModel;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaddleCreatorTest {
    private List<PaddleModel> paddleList;
    @Test
    public void createPaddleTest() {
        paddleList = new ArrayList<PaddleModel>();
        PaddleCreator paddleCreator=new PaddleCreator();
        paddleCreator.create(paddleList);
        assertEquals(2,paddleList.size());
        PaddleModel paddle1=paddleList.get(0);
        PaddleModel paddle2=paddleList.get(1);
        assertEquals(0,paddle1.getPosition().getX());
        assertEquals(30,paddle1.getPosition().getY());
        assertEquals(108,paddle2.getPosition().getX());
        assertEquals(30,paddle2.getPosition().getY());

    }
}
