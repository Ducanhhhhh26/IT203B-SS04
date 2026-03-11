package Excercise.Ex03;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class UserProcessorTest {

    private UserProcessor userProcessor;

    @BeforeEach
    void setUp() {
        userProcessor = new UserProcessor();
    }

    @Test
    void testValidEmail_ShouldReturnSameEmail() {
        String result = userProcessor.processEmail("user@gmail.com");
        assertEquals("user@gmail.com", result);
    }

    @Test
    void testEmailWithoutAtSymbol_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("usergmail.com");
        });
    }

    @Test
    void testEmailWithoutDomain_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("user@");
        });
    }

    @Test
    void testEmailNormalization_ShouldConvertToLowercase() {
        String result = userProcessor.processEmail("Example@Gmail.com");
        assertEquals("example@gmail.com", result);
    }
}