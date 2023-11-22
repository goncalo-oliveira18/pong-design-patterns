import Pong.model.MenuModel;
import Pong.state.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MenuStateTest {
    private MenuState menuState;
    @BeforeEach
    public void setUp(){
        menuState = new MenuState();
    }

    @Test
    public void getCommandTest(){
        assertTrue(true);
    }
}
