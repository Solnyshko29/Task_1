import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {
    @Mock
    Bun bun;

    @Mock
    Ingredient sauce;

    @Mock
    Ingredient filling;

    @Mock
    Ingredient cheese;

    @Test
    public void checkPriceCalculation() {
        when(bun.getPrice()).thenReturn(60f);
        when(sauce.getPrice()).thenReturn(50f);
        when(filling.getPrice()).thenReturn(100f);

        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        assertEquals(270f, burger.getPrice());
    }

    @Test
    public void checkSetBuns() {
        Burger burger = new Burger();

        burger.setBuns(bun);

        assertEquals(bun, burger.bun);
    }

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    public void checkAddIngredient(IngredientType type) {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(type, "Сыр", 30f);

        burger.addIngredient(ingredient);

        assertEquals(List.of(ingredient), burger.ingredients);
    }

    @Test
    public void checkRemoveIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.addIngredient(cheese);

        burger.removeIngredient(1);

        assertEquals(List.of(sauce, cheese), burger.ingredients);
    }

    @Test
    public void checkMoveIngredient() {
        Burger burger = new Burger();
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        burger.addIngredient(cheese);

        burger.moveIngredient(0, 2);

        assertEquals(List.of(filling, cheese, sauce), burger.ingredients);
    }

    @Test
    public void checkReceipt() {
        Burger burger = new Burger();
        burger.setBuns(new Bun("Кунжутная", 60f));
        burger.addIngredient(new Ingredient(IngredientType.SAUCE, "Кетчуп", 50f));
        burger.addIngredient(new Ingredient(IngredientType.FILLING, "Котлета", 100f));

        String expectedReceipt = String.format(
                "(==== Кунжутная ====)%n" +
                "= sauce Кетчуп =%n" +
                "= filling Котлета =%n" +
                "(==== Кунжутная ====)%n" +
                "%nPrice: %f%n", 270f);

        assertEquals(expectedReceipt, burger.getReceipt());
    }
}
