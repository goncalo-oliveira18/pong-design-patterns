package Pong.model.game.elements;

import Pong.model.game.elements.PaddleOneStrategy;
import Pong.model.game.elements.PaddleTwoStrategy;
import Pong.model.game.elements.Position;
import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PadelStrategyTest {
    private PaddleTwoStrategy paddleTwoStrategy;
    private PaddleOneStrategy paddleOneStrategy;
    @BeforeEach
    public void setUp(){
        paddleOneStrategy=new PaddleOneStrategy();
        paddleTwoStrategy=new PaddleTwoStrategy();
    }
    @Test
    public void getColorTest(){
        assertEquals(TextColor.ANSI.BLUE,paddleOneStrategy.getColor());
        assertEquals(TextColor.ANSI.RED,paddleTwoStrategy.getColor());

    }
    @Test
    public void testMoveUp_Down(){
        //paddlestrategytwo
        Position position = new Position(10,10);
        paddleTwoStrategy.moveUpOne(position);
        assertEquals(10,position.getY());
        paddleTwoStrategy.moveDownOne(position);
        assertEquals(10,position.getY());
        paddleTwoStrategy.moveUpTwo(position);
        paddleTwoStrategy.moveUpTwo(position);
        assertEquals(-2,position.getY());
        paddleTwoStrategy.moveDownTwo(position);
        paddleTwoStrategy.moveDownTwo(position);
        paddleTwoStrategy.moveDownTwo(position);
        assertEquals(16,position.getY());
        assertEquals(10,position.getX());

        //paddlestrategyone
        position = new Position(10,10);
        paddleOneStrategy.moveUpTwo(position);
        assertEquals(10,position.getY());
        paddleOneStrategy.moveDownTwo(position);
        assertEquals(10,position.getY());
        paddleOneStrategy.moveUpOne(position);
        paddleOneStrategy.moveUpOne(position);
        assertEquals(-2,position.getY());
        paddleOneStrategy.moveDownOne(position);
        paddleOneStrategy.moveDownOne(position);
        paddleOneStrategy.moveDownOne(position);
        assertEquals(16,position.getY());
        assertEquals(10,position.getX());
    }
}
