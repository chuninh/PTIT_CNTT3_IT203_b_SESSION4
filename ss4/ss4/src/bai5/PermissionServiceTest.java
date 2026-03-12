package bai5;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PermissionServiceTest {

    PermissionService service = new PermissionService();
    User user;

    @AfterEach
    void tearDown() {
        user = null;
    }

    @Test
    void adminCanDeleteUser() {
        user = new User(Role.ADMIN);

        boolean result = service.canPerformAction(user, Action.DELETE_USER);

        assertTrue(result);
    }

    @Test
    void adminCanLockUser() {
        user = new User(Role.ADMIN);

        boolean result = service.canPerformAction(user, Action.LOCK_USER);

        assertTrue(result);
    }

    @Test
    void adminCanViewProfile() {
        user = new User(Role.ADMIN);

        boolean result = service.canPerformAction(user, Action.VIEW_PROFILE);

        assertTrue(result);
    }

    // ===== MODERATOR TEST =====

    @Test
    void moderatorCannotDeleteUser() {
        user = new User(Role.MODERATOR);

        boolean result = service.canPerformAction(user, Action.DELETE_USER);

        assertFalse(result);
    }

    @Test
    void moderatorCanLockUser() {
        user = new User(Role.MODERATOR);

        boolean result = service.canPerformAction(user, Action.LOCK_USER);

        assertTrue(result);
    }

    @Test
    void moderatorCanViewProfile() {
        user = new User(Role.MODERATOR);

        boolean result = service.canPerformAction(user, Action.VIEW_PROFILE);

        assertTrue(result);
    }

    // ===== USER TEST =====

    @Test
    void userCannotDeleteUser() {
        user = new User(Role.USER);

        boolean result = service.canPerformAction(user, Action.DELETE_USER);

        assertFalse(result);
    }

    @Test
    void userCannotLockUser() {
        user = new User(Role.USER);

        boolean result = service.canPerformAction(user, Action.LOCK_USER);

        assertFalse(result);
    }

    @Test
    void userCanViewProfile() {
        user = new User(Role.USER);

        boolean result = service.canPerformAction(user, Action.VIEW_PROFILE);

        assertTrue(result);
    }
}