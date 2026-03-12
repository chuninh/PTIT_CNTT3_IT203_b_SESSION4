package bai3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserProcessorTest {
    private UserProcessor userProcessor;
    @BeforeEach
    void setUp() {
        userProcessor = new UserProcessor();
    }
    @Test
    void testValidEmailShouldReturnSameEmail() {
        String result = userProcessor.processEmail("user@gmail.com");
        assertEquals("user@gmail.com", result);
    }
    @Test
    void testEmailWithoutAtShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("usergmail.com");
        });
    }
    @Test
    void testEmailWithoutDomainShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail("user@");
        });
    }
    @Test
    void testEmailShouldBeConvertedToLowercase() {
        String result = userProcessor.processEmail("Example@Gmail.com");
        assertEquals("example@gmail.com", result);
    }
}
