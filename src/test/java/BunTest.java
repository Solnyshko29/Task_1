import org.junit.jupiter.api.Test;
import praktikum.Bun;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {
    @Test
    public void checkBunArguments() {
        String nameBun = "С кунжутом";
        float priceBun = 57;
        Bun bun = new Bun(nameBun, priceBun);
        assertEquals(nameBun, bun.getName());
        assertEquals(priceBun, bun.getPrice());
    }
}
