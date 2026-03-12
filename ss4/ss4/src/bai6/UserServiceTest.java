package bai6;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    UserService service = new UserService();
    @Test
    void shouldUpdateProfileWhenEmailAndBirthDateAreValid() {
        User existing = new User("old@gmail.com",
                LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com",
                        LocalDate.of(1999,1,1));

        List<User> users = new ArrayList<>();
        User result = service.updateProfile(existing, newProfile, users);
        assertNotNull(result);
    }
    @Test
    void shouldRejectUpdateWhenBirthDateIsInFuture() {

        User existing = new User("user@gmail.com",
                LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com",
                        LocalDate.now().plusDays(1));

        List<User> users = new ArrayList<>();
        User result = service.updateProfile(existing, newProfile, users);
        assertNull(result);
    }
    @Test
    void shouldRejectUpdateWhenEmailAlreadyExists() {
        User existing = new User("user@gmail.com",
                LocalDate.of(2000,1,1));
        User otherUser =
                new User("duplicate@gmail.com",
                        LocalDate.of(1995,1,1));

        UserProfile newProfile =
                new UserProfile("duplicate@gmail.com",
                        LocalDate.of(1999,1,1));

        List<User> users = new ArrayList<>();
        users.add(otherUser);
        User result = service.updateProfile(existing, newProfile, users);
        assertNull(result);
    }
    @Test
    void shouldAllowUpdateWhenEmailIsSameAsCurrentUser() {

        User existing = new User("user@gmail.com",
                LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("user@gmail.com",
                        LocalDate.of(1999,5,5));

        List<User> users = new ArrayList<>();

        User result = service.updateProfile(existing, newProfile, users);

        assertNotNull(result);
    }
    @Test
    void shouldUpdateWhenUserListIsEmpty() {

        User existing = new User("old@gmail.com",
                LocalDate.of(2000,1,1));

        UserProfile newProfile =
                new UserProfile("new@gmail.com",
                        LocalDate.of(1998,1,1));

        List<User> users = new ArrayList<>();

        User result = service.updateProfile(existing, newProfile, users);

        assertNotNull(result);
    }

    @Test
    void shouldRejectWhenMultipleRulesAreBroken() {

        User existing = new User("user@gmail.com",
                LocalDate.of(2000,1,1));

        User otherUser =
                new User("duplicate@gmail.com",
                        LocalDate.of(1990,1,1));

        UserProfile newProfile =
                new UserProfile("duplicate@gmail.com",
                        LocalDate.now().plusDays(2));

        List<User> users = new ArrayList<>();
        users.add(otherUser);
        User result = service.updateProfile(existing, newProfile, users);
        assertNull(result);
    }
}
