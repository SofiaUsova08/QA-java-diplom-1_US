package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import static praktikum.IngredientType.SAUCE;

class IngredientTest {

    private Ingredient ingredient;

    @BeforeEach
    void setUp() {
        ingredient = new Ingredient(SAUCE, "Barbecue", 10.50f);
    }

    @Test
    void getPriceReturnCorrectResult() {
        float actualPrice = ingredient.getPrice();
        assertEquals(10.50f, actualPrice, "Несовпадение price");
    }

    @Test
    void getNameReturnCorrectResult() {
        String actualName = ingredient.getName();
        assertEquals("Barbecue", actualName, "Несовпадение name");
    }

    @ParameterizedTest
    @CsvSource({
            "SAUCE, Barbecue, 10.50",
            "FILLING, crabCutlet, 1000.50"
    })
    void getTypeReturnCorrectResult(IngredientType type, String name, float price) {
        Ingredient ingredientParameterized = new Ingredient(type, name, price);
        IngredientType actual = ingredientParameterized.getType();
        assertEquals(type, actual, "Несовпадение ingredientType");
    }
}