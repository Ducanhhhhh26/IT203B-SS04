package Ex06;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    UserService service = new UserService();

    @Test
    void updateProfile_ShouldSucceed_WhenEmailAndBirthDateValid() {

        User user = new User("old@gmail.com", LocalDate.of(2000,1,1));
        List<User> users = new ArrayList<>();
        users.add(user);

        UserProfile profile = new UserProfile("new@gmail.com", LocalDate.of(1999,5,5));

        User updatedUser = service.updateProfile(user, profile, users);

        assertNotNull(updatedUser);
    }

    @Test
    void updateProfile_ShouldFail_WhenBirthDateInFuture() {

        User user = new User("user@gmail.com", LocalDate.of(2000,1,1));
        List<User> users = List.of(user);

        UserProfile profile = new UserProfile("new@gmail.com", LocalDate.now().plusDays(1));

        User result = service.updateProfile(user, profile, users);

        assertNull(result);
    }

    @Test
    void updateProfile_ShouldFail_WhenEmailAlreadyExists() {

        User user1 = new User("user1@gmail.com", LocalDate.of(2000,1,1));
        User user2 = new User("user2@gmail.com", LocalDate.of(1999,1,1));

        List<User> users = List.of(user1, user2);

        UserProfile profile = new UserProfile("user2@gmail.com", LocalDate.of(1995,5,5));

        User result = service.updateProfile(user1, profile, users);

        assertNull(result);
    }

    @Test
    void updateProfile_ShouldAllow_WhenEmailUnchanged() {

        User user = new User("user@gmail.com", LocalDate.of(2000,1,1));
        List<User> users = List.of(user);

        UserProfile profile = new UserProfile("user@gmail.com", LocalDate.of(1998,2,2));

        User result = service.updateProfile(user, profile, users);

        assertNotNull(result);
    }

    @Test
    void updateProfile_ShouldSucceed_WhenUserListEmpty() {

        User user = new User("user@gmail.com", LocalDate.of(2000,1,1));
        List<User> users = new ArrayList<>();

        UserProfile profile = new UserProfile("new@gmail.com", LocalDate.of(1995,5,5));

        User result = service.updateProfile(user, profile, users);

        assertNotNull(result);
    }

    @Test
    void updateProfile_ShouldFail_WhenEmailDuplicateAndBirthDateFuture() {

        User user1 = new User("user1@gmail.com", LocalDate.of(2000,1,1));
        User user2 = new User("user2@gmail.com", LocalDate.of(1999,1,1));

        List<User> users = List.of(user1, user2);

        UserProfile profile = new UserProfile("user2@gmail.com", LocalDate.now().plusDays(5));

        User result = service.updateProfile(user1, profile, users);

        assertNull(result);
    }
}