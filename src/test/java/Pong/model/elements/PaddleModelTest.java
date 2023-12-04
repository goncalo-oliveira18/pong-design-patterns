package Pong.model.elements;

import Pong.model.game.elements.*;
import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class PaddleModelTest {
    private PaddleModel paddleOne;
    private PaddleStrategy paddleStrategyOne;
    private PaddleModel paddleTwo;
    private PaddleStrategy paddleStrategyTwo;
    @BeforeEach
    public void setUp(){
        paddleStrategyOne = new PaddleOneStrategy();
        paddleOne =new PaddleModel(10,20,4,8, paddleStrategyOne);

        paddleStrategyTwo = new PaddleTwoStrategy();
        paddleTwo =new PaddleModel(10,20,4,8, paddleStrategyTwo);
    }
    @Test
    public void testPaddleConstructor(){
        Position position = paddleOne.getPosition();
        assertNotNull(position);
        assertEquals(20, position.getY());
    }
    @Test
    public void testMoveUp_Down(){
        paddleOne.setPosition(paddleOne.moveUpOne());
        paddleOne.setPosition(paddleOne.moveDownOne());
        assertEquals(20, paddleOne.getPosition().getY());
        paddleOne.setPosition(paddleOne.moveUpOne());
        paddleOne.setPosition(paddleOne.moveUpOne());
        assertEquals(14, paddleOne.getPosition().getY());
        paddleOne.setPosition(paddleOne.moveDownOne());
        paddleOne.setPosition(paddleOne.moveDownOne());
        paddleOne.setPosition(paddleOne.moveDownOne());
        assertEquals(23, paddleOne.getPosition().getY());

        paddleTwo.setPosition(paddleTwo.moveUpTwo());
        paddleTwo.setPosition(paddleTwo.moveDownTwo());
        assertEquals(20, paddleTwo.getPosition().getY());
        paddleTwo.setPosition(paddleTwo.moveUpTwo());
        paddleTwo.setPosition(paddleTwo.moveUpTwo());
        assertEquals(14, paddleTwo.getPosition().getY());
        paddleTwo.setPosition(paddleTwo.moveDownTwo());
        paddleTwo.setPosition(paddleTwo.moveDownTwo());
        paddleTwo.setPosition(paddleTwo.moveDownTwo());
        assertEquals(23, paddleTwo.getPosition().getY());
    }
    @Test
    public void getColorTest(){
        assertEquals(TextColor.ANSI.BLUE,paddleOne.getColor());
        assertEquals(TextColor.ANSI.RED,paddleTwo.getColor());
    }


}
