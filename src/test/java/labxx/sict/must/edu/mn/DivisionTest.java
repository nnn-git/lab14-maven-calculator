package labxx.sict.must.edu.mn;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DivisionTest {
    
    @Test
    void testDivideNormal() {
        // Хэвийн хуваалт (Branch 2: b != 0)
        Division calc = new Division();
        assertEquals(2.5, calc.divide(5.0, 2.0), "Хэвийн хуваах үйлдэл");
    }

    @Test
    void testDivideByZero() {
        // Тэгээр хуваах үед алдааг тестлэх (Branch 1: b == 0)
        Division calc = new Division();
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10.0, 0.0), "Тэгээр хуваах нь IllegalArgumentException үүсгэх ёстой");
    }
}
