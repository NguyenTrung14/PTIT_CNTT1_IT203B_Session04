package com.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

enum Role {
    ADMIN, MODERATOR, USER
}

enum Action {
    DELETE_USER, LOCK_USER, VIEW_PROFILE
}

class User {
    private String username;
    private Role role;

    public User(String username, Role role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }
}

class PermissionService {

    public boolean canPerformAction(User user, Action action) {
        if (user == null || action == null) {
            return false;
        }

        switch (user.getRole()) {
            case ADMIN:
                return true;

            case MODERATOR:
                return action == Action.LOCK_USER || action == Action.VIEW_PROFILE;

            case USER:
                return action == Action.VIEW_PROFILE;

            default:
                return false;
        }
    }
}

public class ex5 {

    private User user;
    private PermissionService permissionService = new PermissionService();

    @AfterEach
    void tearDown() {
        user = null;
    }

    @Test
    void testAdminPermissions() {

        user = new User("admin1", Role.ADMIN);

        assertAll(
                () -> assertTrue(permissionService.canPerformAction(user, Action.DELETE_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, Action.LOCK_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, Action.VIEW_PROFILE))
        );
    }

    @Test
    void testModeratorPermissions() {

        user = new User("moderator1", Role.MODERATOR);

        assertAll(
                () -> assertFalse(permissionService.canPerformAction(user, Action.DELETE_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, Action.LOCK_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, Action.VIEW_PROFILE))
        );
    }

    @Test
    void testUserPermissions() {

        user = new User("user1", Role.USER);

        assertAll(
                () -> assertFalse(permissionService.canPerformAction(user, Action.DELETE_USER)),
                () -> assertFalse(permissionService.canPerformAction(user, Action.LOCK_USER)),
                () -> assertTrue(permissionService.canPerformAction(user, Action.VIEW_PROFILE))
        );
    }
}