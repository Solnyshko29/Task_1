import org.junit.jupiter.api.Test;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {
    @Test
    public void checkIngredientArguments() {
        IngredientType typeIngredient = IngredientType.FILLING;
        String nameIngredient = "Салат";
        float priceIngredient = 30;
        Ingredient ingredient = new Ingredient(typeIngredient, nameIngredient, priceIngredient);

        assertEquals(typeIngredient, ingredient.getType());
        assertEquals(nameIngredient, ingredient.getName());
        assertEquals(priceIngredient, ingredient.getPrice());
    }
}
