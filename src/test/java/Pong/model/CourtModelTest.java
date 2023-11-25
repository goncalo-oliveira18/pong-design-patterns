package Pong.model;

import Pong.model.Position;
import Pong.model.CourtModel;
import Pong.model.creator.factory.CourtFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CourtModelTest {
    private CourtModel courtModel;
    private CourtFactory courtFactory;
    @BeforeEach
    public void setUp(){
        courtModel=new CourtModel();
        courtFactory = mock(CourtFactory.class);
        doNothing().when(courtFactory).createElements();
    }
    @Test
    public void createELementsTest(){
        courtModel.setCourtFactory(courtFactory);
        courtModel.createElements();
        verify(courtFactory, times(1)).createElements();
        verifyNoMoreInteractions(courtFactory);
    }

}
