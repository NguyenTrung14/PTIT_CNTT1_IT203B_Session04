package com.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class User {
    private String username;
    private String email;
    private LocalDate birthDate;

    public User(String username, String email, LocalDate birthDate) {
        this.username = username;
        this.email = email;
        this.birthDate = birthDate;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
}

class UserProfile {
    private String email;
    private LocalDate birthDate;

    public UserProfile(String email, LocalDate birthDate) {
        this.email = email;
        this.birthDate = birthDate;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }
}

class UserService {

    public User updateProfile(User existingUser, UserProfile newProfile, List<User> allUsers) {
        if (existingUser == null || newProfile == null) {
            return null;
        }

        if (newProfile.getBirthDate() != null && newProfile.getBirthDate().isAfter(LocalDate.now())) {
            return null;
        }

        String newEmail = newProfile.getEmail();

        if (newEmail != null && !newEmail.equals(existingUser.getEmail())) {
            if (allUsers != null) {
                for (User user : allUsers) {
                    if (user != null
                            && user != existingUser
                            && newEmail.equals(user.getEmail())) {
                        return null;
                    }
                }
            }
        }

        existingUser.setEmail(newProfile.getEmail());
        existingUser.setBirthDate(newProfile.getBirthDate());
        return existingUser;
    }
}

public class ex6 {

    private final UserService userService = new UserService();

    @Test
    void shouldUpdateProfileSuccessfullyWhenEmailAndBirthDateAreValid() {

        User existingUser = new User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        UserProfile newProfile = new UserProfile("new@gmail.com", LocalDate.of(2003, 5, 20));

        List<User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new User("an", "another@gmail.com", LocalDate.of(2000, 3, 15)));

        User updatedUser = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(updatedUser);
        assertEquals("new@gmail.com", updatedUser.getEmail());
        assertEquals(LocalDate.of(2003, 5, 20), updatedUser.getBirthDate());
    }

    @Test
    void shouldRejectUpdateWhenBirthDateIsInTheFuture() {

        User existingUser = new User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        UserProfile newProfile = new UserProfile("new@gmail.com", LocalDate.now().plusDays(1));

        List<User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);

        User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
        assertEquals("old@gmail.com", existingUser.getEmail());
        assertEquals(LocalDate.of(2004, 1, 10), existingUser.getBirthDate());
    }

    @Test
    void shouldRejectUpdateWhenNewEmailAlreadyExistsForAnotherUser() {

        User existingUser = new User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        UserProfile newProfile = new UserProfile("taken@gmail.com", LocalDate.of(2002, 8, 8));

        List<User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new User("an", "taken@gmail.com", LocalDate.of(2001, 2, 2)));

        User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
        assertEquals("old@gmail.com", existingUser.getEmail());
        assertEquals(LocalDate.of(2004, 1, 10), existingUser.getBirthDate());
    }

    @Test
    void shouldAllowUpdateWhenEmailRemainsUnchanged() {

        User existingUser = new User("trung", "same@gmail.com", LocalDate.of(2004, 1, 10));
        UserProfile newProfile = new UserProfile("same@gmail.com", LocalDate.of(2000, 12, 12));

        List<User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new User("an", "other@gmail.com", LocalDate.of(2001, 2, 2)));

        User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals("same@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(2000, 12, 12), result.getBirthDate());
    }

    @Test
    void shouldUpdateSuccessfullyWhenEmailIsValidAndUserListIsEmpty() {

        User existingUser = new User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        UserProfile newProfile = new UserProfile("valid@gmail.com", LocalDate.of(2002, 6, 6));

        List<User> allUsers = new ArrayList<>();

        User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNotNull(result);
        assertEquals("valid@gmail.com", result.getEmail());
        assertEquals(LocalDate.of(2002, 6, 6), result.getBirthDate());
    }

    @Test
    void shouldRejectUpdateWhenEmailIsDuplicatedAndBirthDateIsInTheFuture() {

        User existingUser = new User("trung", "old@gmail.com", LocalDate.of(2004, 1, 10));
        UserProfile newProfile = new UserProfile("taken@gmail.com", LocalDate.now().plusDays(5));

        List<User> allUsers = new ArrayList<>();
        allUsers.add(existingUser);
        allUsers.add(new User("an", "taken@gmail.com", LocalDate.of(2001, 2, 2)));

        User result = userService.updateProfile(existingUser, newProfile, allUsers);

        assertNull(result);
        assertEquals("old@gmail.com", existingUser.getEmail());
        assertEquals(LocalDate.of(2004, 1, 10), existingUser.getBirthDate());
    }
}