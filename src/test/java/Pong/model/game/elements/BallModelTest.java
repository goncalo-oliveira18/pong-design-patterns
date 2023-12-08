package Pong.model.game.elements;

import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.PaddleStrategy;
import Pong.model.game.elements.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BallModelTest {
    private BallModel ball;

    @BeforeEach
    public void setup(){
        ball = new BallModel(5, 10, 4);
    }

    @Test
    public void testBallConstructor(){
        Position position = ball.getPosition();
        assertNotNull(position);
        assertEquals(5, position.getX());
        assertEquals(10, position.getY());
        int x_direction = ball.getXDirection();
        int y_direction = ball.getYDirection();
        assertTrue(x_direction == 1 || x_direction == -1);
        assertTrue(y_direction == 1 || y_direction == -1);
    }

    @Test
    public void testSetDirection() {
        BallModel mock_ball = mock(BallModel.class);
        mock_ball.setXDirection(5);
        mock_ball.setXDirection(5);
        mock_ball.setXDirection(10);
        verify(mock_ball, times(2)).setXDirection(5);
        verify(mock_ball, times(1)).setXDirection(10);

        mock_ball.setYDirection(5);
        mock_ball.setYDirection(5);
        mock_ball.setYDirection(10);
        verify(mock_ball, times(2)).setYDirection(5);
        verify(mock_ball, times(1)).setYDirection(10);
    }

    @Test
    public void testGetDirection() {
        ball.setXDirection(5);
        ball.setYDirection(6);
      
        assertEquals(5,ball.getXDirection());
        assertEquals(6,ball.getYDirection());

        ball.setXDirection(7);
        ball.setYDirection(8);

        assertEquals(7,ball.getXDirection());
        assertEquals(8,ball.getYDirection());
    }

    @Test
    public void testMove() {
        ball.setXDirection(1);
        ball.setYDirection(-1);
        Position p1 = ball.move();
        Position expectedPosition1 = new Position(6, 9);
        assertEquals(expectedPosition1.getX(), p1.getX());
        assertEquals(expectedPosition1.getY(), p1.getY());


        ball.setXDirection(-1);
        ball.setYDirection(1);
        Position p2 = ball.move();
        Position expectedPosition2 = new Position(4, 11);
        assertEquals(expectedPosition2.getX(), p2.getX());
        assertEquals( expectedPosition2.getY(), p2.getY());

    }

    @Test
    public void testSetGetSpeed() {
        ball.setSpeed(5);
        assertEquals(5, ball.getSpeed());
        ball.setSpeed(7);
        assertEquals(7, ball.getSpeed());

    }

    @Test
    public void testCollisionWithPaddle(){
        PaddleStrategy paddleStrategy = mock(PaddleStrategy.class);
        PaddleModel paddleLeftCollision = new PaddleModel(1, 10, 4, 4, paddleStrategy);
        PaddleModel paddleRightCollision = new PaddleModel(9, 10, 4, 4, paddleStrategy);
        PaddleModel paddleLeftNoCollision = new PaddleModel(0, 10, 4, 4, paddleStrategy);
        PaddleModel paddleRightNoCollision = new PaddleModel(10, 10, 4, 4, paddleStrategy);
        assertTrue(ball.collision(paddleLeftCollision));
        assertTrue(ball.collision(paddleRightCollision));
        assertFalse(ball.collision(paddleLeftNoCollision));
        assertFalse(ball.collision(paddleRightNoCollision));

        PaddleModel paddleUpCollision = new PaddleModel(5, 7, 4, 3, paddleStrategy);
        PaddleModel paddleDownCollision = new PaddleModel(5, 14, 4, 3, paddleStrategy);
        PaddleModel paddleUpNoCollision = new PaddleModel(5, 6, 4, 3, paddleStrategy);
        PaddleModel paddleDownNoCollision = new PaddleModel(5, 15, 4, 3, paddleStrategy);
        assertTrue(ball.collision(paddleUpCollision));
        assertTrue(ball.collision(paddleDownCollision));
        assertFalse(ball.collision(paddleUpNoCollision));
        assertFalse(ball.collision(paddleDownNoCollision));

        PaddleModel paddleOtherCollision1 = new PaddleModel(7, 7, 4, 3, paddleStrategy);
        PaddleModel paddleOtherCollision2 = new PaddleModel(8, 13, 4, 3, paddleStrategy);
        PaddleModel paddleOtherNoCollision1 = new PaddleModel(0, 0, 2, 1, paddleStrategy);
        PaddleModel paddleOtherNoCollision2 = new PaddleModel(23, 27, 1, 2, paddleStrategy);
        assertTrue(ball.collision(paddleOtherCollision1));
        assertTrue(ball.collision(paddleOtherCollision2));
        assertFalse(ball.collision(paddleOtherNoCollision1));
        assertFalse(ball.collision(paddleOtherNoCollision2));

    }

    @Test
    public void getHeightTest(){
        assertEquals(ball.height, ball.getHeight());
    }

    @Test
    public void setHeightTest(){
        ball.setHeight(10);
        assertEquals(10, ball.height);
        ball.setHeight(2);
        assertEquals(2, ball.height);
    }

    @Test
    public void setWidthTest(){
        ball.setWidth(3);
        assertEquals(3, ball.width);
        ball.setWidth(37);
        assertEquals(37, ball.width);
    }
}
