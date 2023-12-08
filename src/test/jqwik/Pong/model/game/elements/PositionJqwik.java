package Pong.model.game.elements;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PositionJqwik {
    @Property
    public void equals(@ForAll int x, @ForAll int y) {
        Position position1 = new Position(x, y);
        Position position2 = new Position(x, y);
        assertTrue(position1.equals(position2));
    }

    @Property
    public void equals(@ForAll int x1, @ForAll int y1, @ForAll int x2, @ForAll int y2) {
        Position position1 = new Position(x1, y1);
        Position position2 = new Position(x2, y2);
        assertEquals(position1.equals(position2), x1==x2 && y1==y2);
    }
    

}
