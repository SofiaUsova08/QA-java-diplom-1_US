package praktikum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static praktikum.IngredientType.FILLING;

@ExtendWith(MockitoExtension.class)
class BurgerTest {

    @Mock
    Bun mockBun;

    @Mock
    Ingredient mockIngredient;
    @Mock
    Ingredient mockIngredientForMoving;

    @Spy
    Burger burgerSpy;

    @Test
    void setBuns_ShouldSetCorrectBun() {
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        assertEquals(mockBun, burger.bun, "Булочка должна быть установлена корректно");
    }

    @Test
    void addIngredient_ShouldAddIngredient() {
        Burger burger = new Burger();
        List<Ingredient> list = new ArrayList<>();
        list.add(mockIngredient);
        burger.addIngredient(mockIngredient);
        assertEquals(list, burger.ingredients, "Ингридиент должен быть добавлен");
    }

    @Test
    void removeIngredient_ShouldRemoveIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(mockIngredient);
        burger.removeIngredient(0);

        assertAll("Проверка что size() = 0 после удаления и что список ingredients не содержит mockIngredient",
                () -> assertEquals(0, burger.ingredients.size()),
                () -> assertFalse(burger.ingredients.contains(mockIngredient))
        );
    }

    @Test
    void moveIngredient_ShouldMoveIngredientCorrect() {
        Burger burger = new Burger();
        burger.addIngredient(mockIngredient);
        burger.addIngredient(mockIngredientForMoving);
        burger.moveIngredient(1, 0);

        assertAll("Проверка что ingredients по прежнему содержит 2 ингридиента и mockIngredientForMoving переместили на 0 индекс в списке а mockIngredient на 1",
                () -> assertEquals(2, burger.ingredients.size()),
                () -> assertTrue(burger.ingredients.contains(mockIngredient)),
                () -> assertTrue(burger.ingredients.contains(mockIngredientForMoving)),
                () -> assertEquals(burger.ingredients.get(1), mockIngredient),
                () -> assertEquals(burger.ingredients.get(0), mockIngredientForMoving)
        );
    }

    @Test
    void getPrice_ShouldReturnCorrectPrice() {
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);
        Mockito.when(mockBun.getPrice()).thenReturn(100.0f);
        Mockito.when(mockIngredient.getPrice()).thenReturn(100.0f);
        float actualResult = burger.getPrice();

        assertEquals(300.0f, actualResult, "getPrice() должен вернуть: цена булочки (mockBun) * 2 + цена ингредиентов (mockIngredient) итого 100*2+100=300");
    }


    @Test
    void getReceipt_ShouldCallGetPrice() {
        burgerSpy.setBuns(mockBun);
        Mockito.when(mockBun.getName()).thenReturn("Булочка");
        burgerSpy.getReceipt();
        Mockito.verify(burgerSpy, Mockito.times(1)).getPrice();
    }


    @Test
    void getReceipt_ShouldReturnCorrectReceipt() {
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        Mockito.when(mockBun.getName()).thenReturn("Булочка с корицей");
        Mockito.when(mockIngredient.getType()).thenReturn(FILLING);
        Mockito.when(mockIngredient.getName()).thenReturn("Курочка");
        burger.getReceipt();

        assertAll("Проверка что Receipt в целом содержит строки из моков (прайс тут 0,000000 по умолчанию вернется) ",
                () -> assertTrue(burger.getReceipt().contains("Булочка с корицей")),
                () -> assertTrue(burger.getReceipt().contains("filling")),
                () -> assertTrue(burger.getReceipt().contains("Курочка")),
                () -> assertTrue(burger.getReceipt().contains("0,000000"))
        );
    }
}

/* Реализация с разделенными asserts

@Test
    void getReceipt() {
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);
        Mockito.when(mockBun.getName()).thenReturn("Булочка с корицей");
        assertTrue(burger.getReceipt().contains("Булочка с корицей"));
    }

        @Test
    void getReceipt() {
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);
        Mockito.when(mockIngredient.getType()).thenReturn(FILLING);
        assertTrue(burger.getReceipt().contains("filling"));
    }

        @Test
    void getReceipt() {
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);
        Mockito.when(mockIngredient.getName()).thenReturn("Курочка");
        assertTrue(burger.getReceipt().contains("Курочка"));
    }

            @Test
    void getReceipt() {
        Burger burger = new Burger();
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);
        assertTrue(burger.getReceipt().contains("0,000000"));
    }




 */