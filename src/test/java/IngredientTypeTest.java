import org.junit.jupiter.api.Test;
import praktikum.IngredientType;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IngredientTypeTest {
    @Test
    public void checkIngredientTypeCountAndValues() {
        IngredientType[] values = IngredientType.values();

        assertEquals(2, values.length);
        assertTrue(asList(values).contains(IngredientType.SAUCE));
        assertTrue(asList(values).contains(IngredientType.FILLING));
    }
}
