package bai2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    UserService userService = new UserService();

    @Test
    void testAge18() {
        boolean result = userService.checkRegistrationAge(18);
        assertTrue(result);
    }
    @Test
    void testAge17() {
        boolean result = userService.checkRegistrationAge(17);
        assertFalse(result);
    }
    @Test
    void testAgeNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            userService.checkRegistrationAge(-1);
        });
    }
}
