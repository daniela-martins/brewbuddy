import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class TeaTest {

    @Test
    void shouldCreateANewTea(){
        //Arrange

        //Act
        Tea tea = new Tea("Yorkshire", Tea.teaType.BLACK, 95,5,true);

        //Assert
        assertNotNull(tea);
        assertEquals("Yorkshire",tea.getName());
        assertEquals(Tea.teaType.BLACK,tea.getType());
        assertEquals(95,tea.getTemperature());
        assertEquals(5, tea.getRating());
        assertTrue(tea.isFavourite());
    }

    @Test
    void shouldThrowExceptionIfNameIsBlank(){
        //Arrange
        Tea.teaType type  = Tea.teaType.BLACK;
        int temperature = 95;
        int rating = 5;
        boolean favourite = true;

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () ->
                new Tea(" ",type, temperature, rating, favourite)
        );
    }

    @Test
    void shouldThrowExceptionIfNameIsNull(){
        //Arrange
        Tea.teaType type  = Tea.teaType.BLACK;
        int temperature = 95;
        int rating = 5;
        boolean favourite = true;

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () ->
                new Tea(null, type, temperature, rating, favourite)
        );
    }

    @Test
    void shouldSetTypeCorrectly() {
        // Arrange
        Tea.teaType type = Tea.teaType.BLACK;
        int temperature = 95;
        int rating = 5;
        boolean favourite = true;

        // Act
        Tea tea = new Tea("Yorkshire", type, temperature, rating, favourite);

        // Assert
        assertEquals(Tea.teaType.BLACK, tea.getType());
    }

    @Test
    void shouldThrowExceptionIfTemperatureIsLower(){
        //Arrange
        String name= "Yorkshire";
        Tea.teaType type = Tea.teaType.BLACK;
        int rating = 5;
        boolean favourite = true;

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () ->
                new Tea(name, type, 70, rating, favourite)
        );
    }

    @Test
    void shouldThrowExceptionIfTemperatureIsHigher(){
        //Arrange
        String name= "Yorkshire";
        Tea.teaType type = Tea.teaType.BLACK;
        int rating = 5;
        boolean favourite = true;

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () ->
                new Tea(name, type, 100, rating, favourite)
        );
    }

    @Test
    void shouldThrowExceptionIfRatingIsLower(){
        //Arrange
        String name= "Yorkshire";
        Tea.teaType type = Tea.teaType.BLACK;
        int temperature = 95;
        boolean favourite = true;

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () ->
                new Tea(name, type, temperature, -1, favourite)
        );
    }

    @Test
    void shouldThrowExceptionIfRatingIsHigher(){
        //Arrange
        String name= "Yorkshire";
        Tea.teaType type = Tea.teaType.BLACK;
        int temperature = 95;
        boolean favourite = true;

        //Act + Assert
        assertThrows(IllegalArgumentException.class, () ->
                new Tea(name, type, temperature, 6, favourite)
        );
    }

    @Test
    void shouldSetFavouriteCorrectly() {
        // Arrange
        Tea.teaType type = Tea.teaType.BLACK;
        int temperature = 95;
        int rating = 5;

        // Act
        Tea tea = new Tea("Yorkshire", type, temperature, rating, true);

        // Assert
        assertTrue(tea.isFavourite());
    }

    @Test
    void shouldSetFavouriteFalseCorrectly() {
        // Arrange
        Tea.teaType type = Tea.teaType.INFUSION;
        int temperature = 95;
        int rating = 0;

        // Act
        Tea tea = new Tea("Yorkshire", type, temperature, rating, false);

        // Assert
        assertFalse(tea.isFavourite());
    }

}