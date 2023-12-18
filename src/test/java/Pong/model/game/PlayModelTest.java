package Pong.model.game;

import Pong.model.creator.factory.CourtFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

public class PlayModelTest {
    private CourtFactory courtFactory;
    private PlayModel playModel;
    @BeforeEach
    void setUp(){
        courtFactory = mock(CourtFactory.class);
        playModel = new PlayModel(courtFactory);
    }
    @Test
    void setRestartedFlagTest(){
        assertFalse(playModel.restartedFlag);
        playModel.restartedFlag = true;
        assertTrue(playModel.restartedFlag);
        playModel.setRestartedFlagFalse();
        assertFalse(playModel.restartedFlag);
    }
    @Test
    void getRestartedFlagTest(){
        assertEquals(playModel.restartedFlag, playModel.getRestartedFlag());
        playModel.restartedFlag = true;
        assertEquals(playModel.restartedFlag, playModel.getRestartedFlag());
        playModel.restartedFlag = false;
        assertEquals(playModel.restartedFlag, playModel.getRestartedFlag());
    }
}
