import com.example.Feline;
import com.example.Lion;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;
import static org.junit.Assert.assertThrows;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    private Feline feline;

    private Lion lion;

    @Before
    public void setUp() throws Exception {
        lion = new Lion("Самец", feline);
    }

    @Test
    public void lionDoesHasManeWhenMale() throws Exception {
        Assert.assertEquals(true, lion.doesHaveMane());
    }

    @Test
    public void lionGetKittensReturnsFelineValue() {
        Mockito.when(feline.getKittens()).thenReturn(5);
        Assert.assertEquals(5, lion.getKittens());
    }

    @Test
    public void lionGetFoodReturnsPredatorFood() throws Exception {
        List<String> expected = List.of("Животные");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expected);
        Assert.assertEquals(expected, lion.getFood());
    }

    @Test
    public void lionConstructorThrowsExceptionForInvalidSex() {
        Exception exception = assertThrows(
                Exception.class,
                () -> new Lion("Неизвестно", feline)
        );

        Assert.assertEquals("Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage());
    }

}
