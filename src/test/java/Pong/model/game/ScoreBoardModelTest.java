package Pong.model.game;

import static org.junit.jupiter.api.Assertions.*;

import Pong.model.game.ScoreBoardModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ScoreBoardModelTest {
    private ScoreBoardModel scoreBoardModel;

    @BeforeEach
    public void setUp() {
        scoreBoardModel = new ScoreBoardModel();
    }

    @Test
    public void increaseScore1Test() {
        scoreBoardModel.increaseScore1();
        scoreBoardModel.increaseScore1();
        assertEquals(0, scoreBoardModel.getScore2());
        assertEquals(2, scoreBoardModel.getScore1());
    }

    @Test
    public void increaseScore2Test() {
        scoreBoardModel.increaseScore2();
        scoreBoardModel.increaseScore2();
        assertEquals(0, scoreBoardModel.getScore1());
        assertEquals(2, scoreBoardModel.getScore2());

    }
}
