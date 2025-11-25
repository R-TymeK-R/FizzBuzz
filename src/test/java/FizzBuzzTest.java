import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {
    @Test
    public void powinnoZwrocic() {
        FizzBuzz fiZZBuzz = new FizzBuzz();

        int wynik = FizzBuzz.gra(1);
        Assertions.assertEquals(1, wynik);
    }
}
