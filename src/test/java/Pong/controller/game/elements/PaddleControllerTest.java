package Pong.controller.game.elements;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.Position;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class PaddleControllerTest {
    private PaddleController paddleController1;
    private List<PaddleModel> paddleModelList;
    private PaddleModel paddleModel;
    private KeyStroke key;

    @BeforeEach
    public void setUp(){
        paddleModel = Mockito.mock(PaddleModel.class);
        paddleModelList = Arrays.asList(paddleModel);
        CourtModel model = Mockito.mock(CourtModel.class);
        when(model.getPaddles()).thenReturn(paddleModelList);
        paddleController1=new PaddleController(model);
        key=mock(KeyStroke.class);
    }
    @Test
    public void canPaddleMoveTest() {
        Position position1 = new Position(0, -1);
        Position position2 = new Position(0, -100);
        Position position3 = new Position(30, 0);
        Position position4 = new Position(10, 25);
        Position position5 = new Position(20, CourtModel.getCourtHeight() - 5);
        Position position6 = new Position(20, CourtModel.getCourtHeight() - 4);
        assertFalse(paddleController1.canPaddleMove(position1, 4));
        assertFalse(paddleController1.canPaddleMove(position2, 4));
        assertTrue(paddleController1.canPaddleMove(position3, 5));
        assertTrue(paddleController1.canPaddleMove(position4, 7));
        assertTrue(paddleController1.canPaddleMove(position5, 5));
        assertFalse(paddleController1.canPaddleMove(position6, 5));
    }
    @Test
    public void movePaddleTest() {
        PaddleController paddleControllerSpy = spy(paddleController1);
        Position validPosition = new Position(1, 1);
        int validHeight = 5;
        when(paddleModelList.get(0).getHeight()).thenReturn(validHeight);

        doReturn(true).when(paddleControllerSpy).canPaddleMove(validPosition, validHeight);
        paddleControllerSpy.movePaddle(validPosition, paddleModelList.get(0));

        verify(paddleControllerSpy, times(1)).movePaddle(validPosition, paddleModelList.get(0));
        verify(paddleControllerSpy, times(1)).canPaddleMove(validPosition, validHeight);
        verify(paddleModel, times(1)).setPosition(validPosition);

        Position invalidPosition = new Position(2, 2);
        int invalidHeight = 7;
        when(paddleModelList.get(0).getHeight()).thenReturn(invalidHeight);

        doReturn(false).when(paddleControllerSpy).canPaddleMove(invalidPosition, invalidHeight);
        paddleControllerSpy.movePaddle(invalidPosition, paddleModelList.get(0));
        verify(paddleControllerSpy, times(1)).movePaddle(invalidPosition, paddleModelList.get(0));
        verify(paddleControllerSpy, times(1)).canPaddleMove(invalidPosition, invalidHeight);
        verify(paddleModel, times(0)).setPosition(invalidPosition);
    }
    @Test
    public void keyPressedTest(){
        PaddleController paddleControllerspy=spy(paddleController1);
        when(key.getKeyType()).thenReturn(KeyType.Character);
        when(key.getCharacter()).thenReturn('s');
        doNothing().when(paddleControllerspy).moveDownOne();
        paddleControllerspy.keyPressed(key);
        verify(paddleControllerspy,times(1)).moveDownOne();
        verify(paddleControllerspy,times(0)).moveUpOne();
        verify(paddleControllerspy,times(0)).moveUpTwo();
        verify(paddleControllerspy,times(0)).moveDownTwo();
        verify(paddleControllerspy,times(0)).enterCase();

        reset(paddleControllerspy);
        when(key.getKeyType()).thenReturn(KeyType.Character);
        when(key.getCharacter()).thenReturn('w');
        doNothing().when(paddleControllerspy).moveUpOne();
        paddleControllerspy.keyPressed(key);
        verify(paddleControllerspy,times(0)).moveDownOne();
        verify(paddleControllerspy,times(1)).moveUpOne();
        verify(paddleControllerspy,times(0)).moveUpTwo();
        verify(paddleControllerspy,times(0)).moveDownTwo();
        verify(paddleControllerspy,times(0)).enterCase();


        reset(paddleControllerspy);
        when(key.getKeyType()).thenReturn(KeyType.ArrowUp);
        doNothing().when(paddleControllerspy).moveUpTwo();
        paddleControllerspy.keyPressed(key);
        verify(paddleControllerspy,times(0)).moveDownOne();
        verify(paddleControllerspy,times(0)).moveUpOne();
        verify(paddleControllerspy,times(1)).moveUpTwo();
        verify(paddleControllerspy,times(0)).moveDownTwo();
        verify(paddleControllerspy,times(0)).enterCase();

        reset(paddleControllerspy);
        when(key.getKeyType()).thenReturn(KeyType.ArrowDown);
        doNothing().when(paddleControllerspy).moveDownTwo();
        paddleControllerspy.keyPressed(key);
        verify(paddleControllerspy,times(0)).moveDownOne();
        verify(paddleControllerspy,times(0)).moveUpOne();
        verify(paddleControllerspy,times(0)).moveUpTwo();
        verify(paddleControllerspy,times(1)).moveDownTwo();
        verify(paddleControllerspy,times(0)).enterCase();

        reset(paddleControllerspy);
        when(key.getKeyType()).thenReturn(KeyType.Enter);
        doNothing().when(paddleControllerspy).enterCase();
        paddleControllerspy.keyPressed(key);
        verify(paddleControllerspy,times(0)).moveDownOne();
        verify(paddleControllerspy,times(0)).moveUpOne();
        verify(paddleControllerspy,times(0)).moveUpTwo();
        verify(paddleControllerspy,times(0)).moveDownTwo();
        verify(paddleControllerspy,times(1)).enterCase();

        reset(paddleControllerspy);
        when(key.getKeyType()).thenReturn(KeyType.Backspace);
        verify(paddleControllerspy,times(0)).moveDownOne();
        verify(paddleControllerspy,times(0)).moveUpOne();
        verify(paddleControllerspy,times(0)).moveUpTwo();
        verify(paddleControllerspy,times(0)).moveDownTwo();
        verify(paddleControllerspy,times(0)).enterCase();

    }
    @Test
    public void moveUp_DownTest(){
        /*
        PaddleModel paddleModel1= mock(PaddleModel.class);
        PaddleModel paddleModel2= mock(PaddleModel.class);
        PaddleModel paddleModel3= mock(PaddleModel.class);
        paddleModelList.add(paddleModel1);
        paddleModelList.add(paddleModel2);
        paddleModelList.add(paddleModel3);
        Position position1 = new Position(0, -1);
        Position position2 = new Position(0, -100);
        Position position3 = new Position(30, 0);*/
    }
}

