package com.pawsconnect;

import com.pawsconnect.model.Pet;
import com.pawsconnect.model.User;
import com.pawsconnect.util.PassUtil;
import org.junit.Test;

import static org.junit.Assert.*;

/** Simple unit tests (these don't need the database). */
public class BasicTests {

    @Test
    public void sameHashForSamePassword() {
        assertEquals(PassUtil.hash("abc123"), PassUtil.hash("abc123"));
    }

    @Test
    public void differentPasswordsGiveDifferentHash() {
        assertNotEquals(PassUtil.hash("abc123"), PassUtil.hash("abc124"));
    }

    @Test
    public void hashIs64Characters() {
        assertEquals(64, PassUtil.hash("hello").length());
    }

    @Test
    public void newPetIsAvailable() {
        Pet p = new Pet("Bruno", "Dog", "Labrador", 2, "Male", "Friendly");
        assertTrue(p.isAvailable());
    }

    @Test
    public void adminRoleCheck() {
        User admin = new User("A", "a@a.com", "x", "ADMIN");
        User normal = new User("B", "b@b.com", "x", "USER");
        assertTrue(admin.isAdmin());
        assertFalse(normal.isAdmin());
    }
}
