package praktikum;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BunTest {

    Bun bun = new Bun("Булочка", 17.50f);

    @Test
    void getNameReturnCorrectResult() {
        String expected = "Булочка";
        String actual = bun.getName();
        assertEquals(expected, actual, "Несовпадение name");

    }

    @Test
    void getPriceReturnCorrectResult() {
        float expectedPrice = 17.50f;
        float actualPrice = bun.getPrice();
        assertEquals(expectedPrice, actualPrice, "Несовпадение price");

    }
}

