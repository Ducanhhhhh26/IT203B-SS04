package Excercise.Ex02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    UserService userService = new UserService();

    @Test
    void testAge18_ShouldReturnTrue() {
        boolean result = userService.checkRegistrationAge(18);
        assertTrue(result);
    }

    @Test
    void testAge17_ShouldReturnFalse() {
        boolean result = userService.checkRegistrationAge(17);
        assertFalse(result);
    }

    @Test
    void testAgeNegative_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userService.checkRegistrationAge(-1);
        });
    }
}