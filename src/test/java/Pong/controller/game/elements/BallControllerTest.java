package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.command.Command;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BallControllerTest {
    private BallController ballController;
    private BallModel ball;
    private PaddleModel paddle;
    private CourtModel model;
    private Command command1;
    private Command command2;
    private Command command3;

    @BeforeEach
    public void setUp(){
        model = mock(CourtModel.class);
        ball = mock(BallModel.class);
        List<BallModel> ballModelList = Arrays.asList(ball);
        when(model.getBalls()).thenReturn(ballModelList);
        ballController = new BallController(model);
        paddle=mock(PaddleModel.class);
        command1 = mock(Command.class);
        command2 = mock(Command.class);
        command3 = mock(Command.class);
    }
    @Test
    public void executeTest(){
        assertTrue(true);
    }

    @Test
    public void moveBallTest(){
        BallController ballControllerSpy = spy(ballController);
        Position position = new Position(1, 1);
        when(ball.move()).thenReturn(position);
        doNothing().when(ballControllerSpy).checkYColisions(any());
        ballControllerSpy.move();
        verify(ball, times(1)).move();
        verify(ball, times(1)).setPosition(position);
        verifyNoMoreInteractions(ball);
    }
    @Test
    public void calculatePenetration(){
        when(ball.getPosition()).thenReturn(new Position(105, 105));
        when(paddle.getPosition()).thenReturn(new Position(100, 100));
        when(paddle.getWidth()).thenReturn(20);
        when(paddle.getHeight()).thenReturn(5);
        int penetrationDepth = ballController.calculatePenetrationDepth(ball, paddle);
        assertEquals(0, penetrationDepth);


    }

    @Test
    public void executeCommandsNoExceptionTest() throws IOException, FontFormatException {
        ballController.commandList.add(command1);
        ballController.commandList.add(command2);
        ballController.commandList.add(command3);

        try{
            ballController.executeCommands();
        }catch (RuntimeException e){
            fail();
        }
        verify(command1, times(1)).execute();
        verify(command2, times(1)).execute();
        verify(command3, times(1)).execute();
        verifyNoMoreInteractions(command1, command2, command3);
    }
    @Test
    public void executeCommandsIOExceptionTest() throws IOException, FontFormatException {
        ballController.commandList.add(command1);
        ballController.commandList.add(command2);
        ballController.commandList.add(command3);
        boolean exceptionThrown = false;
        doThrow(IOException.class).when(command3).execute();
        try{
            ballController.executeCommands();
        }catch (RuntimeException e){
            exceptionThrown = true;
        }
        verify(command1, times(1)).execute();
        verify(command2, times(1)).execute();
        verify(command3, times(1)).execute();
        verifyNoMoreInteractions(command1, command2, command3);
        assertTrue(exceptionThrown);
    }
    @Test
    public void executeTestFontFormatException() throws IOException, FontFormatException {
        ballController.commandList.add(command1);
        ballController.commandList.add(command2);
        ballController.commandList.add(command3);
        boolean exceptionThrown = false;
        doThrow(FontFormatException.class).when(command3).execute();
        try {
            ballController.executeCommands();
        } catch (RuntimeException e) {
            exceptionThrown = true;
        }
        verify(command1, times(1)).execute();
        verify(command2, times(1)).execute();
        verify(command3, times(1)).execute();
        verifyNoMoreInteractions(command1, command2, command3);
        assertTrue(exceptionThrown);
    }

    @Test
    public void addCommandTest(){
        assert(ballController.commandList.isEmpty());
        ballController.addCommand(command1);
        assertEquals(1, ballController.commandList.size());
        assertEquals(command1, ballController.commandList.get(0));
        ballController.addCommand(command2);
        assertEquals(2, ballController.commandList.size());
        assertEquals(command1, ballController.commandList.get(0));
        assertEquals(command2, ballController.commandList.get(1));
    }

    @Test
    public void handleCollisionWithPaddleTest(){
        BallController ballControllerSpy = spy(ballController);
        when(ball.getPosition()).thenReturn(new Position(0, 0));
        doReturn(1).when(ballControllerSpy).calculatePenetrationDepth(any(), any());
        ballControllerSpy.handleCollisionWithPaddle(ball, paddle);
        verify(ball, times(1)).setPosition(any(Position.class));
        verify(ball, times(2)).getPosition();
        verify(ball, times(1)).getXDirection();
        doReturn(0).when(ballControllerSpy).calculatePenetrationDepth(any(), any());
        doReturn(-1).when(ballControllerSpy).calculatePenetrationDepth(any(), any());
        verifyNoMoreInteractions(ball);
    }
    @Test
    public void execute(){
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        BallController ballControllerSpy = spy(ballController);
        doNothing().when(ballControllerSpy).executeCommands();
        doNothing().when(ballControllerSpy).move();
        ballControllerSpy.execute(game , gui);
        verify(ballControllerSpy, times(1)).executeCommands();
        verify(ballControllerSpy, times(1)).move();
    }
}
