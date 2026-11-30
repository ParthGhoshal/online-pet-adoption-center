package com.pawsconnect;

import com.pawsconnect.dao.ApplicationDAO;
import com.pawsconnect.dao.DatabaseSetup;
import com.pawsconnect.dao.PetDAO;
import com.pawsconnect.dao.UserDAO;
import com.pawsconnect.model.Application;
import com.pawsconnect.model.Pet;
import com.pawsconnect.model.User;
import com.pawsconnect.util.PassUtil;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

/** Tests the database classes (uses a temporary in-memory database, not your real one). */
public class DaoTest {

    private static UserDAO userDAO = new UserDAO();
    private static PetDAO petDAO = new PetDAO();
    private static ApplicationDAO appDAO = new ApplicationDAO();

    @BeforeClass
    public static void setup() throws Exception {
        System.setProperty("db.url", "jdbc:h2:mem:testdb;MODE=MySQL;DB_CLOSE_DELAY=-1");
        DatabaseSetup.init();
    }

    @Test
    public void registerAndLogin() throws Exception {
        User u = new User("Test", "test1@test.com", PassUtil.hash("pass1234"), "USER");
        assertTrue(userDAO.register(u));
        assertNotNull(userDAO.login("test1@test.com", PassUtil.hash("pass1234")));
        assertNull(userDAO.login("test1@test.com", PassUtil.hash("wrongpass")));
    }

    @Test
    public void duplicateEmailIsNotAllowed() throws Exception {
        User u = new User("Test", "dup@test.com", PassUtil.hash("pass1234"), "USER");
        assertTrue(userDAO.register(u));
        assertFalse(userDAO.register(u));
    }

    @Test
    public void adminCanLogin() throws Exception {
        User admin = userDAO.login("admin@paws.com", PassUtil.hash("admin123"));
        assertNotNull(admin);
        assertTrue(admin.isAdmin());
    }

    @Test
    public void searchByTypeWorks() throws Exception {
        List<Pet> dogs = petDAO.search("", "Dog", "", 0);
        assertFalse(dogs.isEmpty());
        for (Pet p : dogs) {
            assertEquals("Dog", p.getType());
        }
    }

    @Test
    public void searchByMaxAgeWorks() throws Exception {
        List<Pet> young = petDAO.search("", "", "", 1);
        for (Pet p : young) {
            assertTrue(p.getAge() <= 1);
        }
    }

    @Test
    public void addAndDeletePet() throws Exception {
        petDAO.addPet(new Pet("TestPet", "Other", "Mixed", 4, "Male", "just for test"));
        List<Pet> found = petDAO.search("TestPet", "", "", 0);
        assertEquals(1, found.size());

        petDAO.deletePet(found.get(0).getId());
        assertTrue(petDAO.search("TestPet", "", "", 0).isEmpty());
    }

    @Test
    public void adoptionWorkflow() throws Exception {
        User u = new User("Adopter", "adopter@test.com", PassUtil.hash("pass1234"), "USER");
        userDAO.register(u);
        User saved = userDAO.login("adopter@test.com", PassUtil.hash("pass1234"));

        Pet luna = petDAO.search("Luna", "", "", 0).get(0);

        // apply
        assertFalse(appDAO.hasApplied(saved.getId(), luna.getId()));
        appDAO.add(saved.getId(), luna.getId(), "I love cats");
        assertTrue(appDAO.hasApplied(saved.getId(), luna.getId()));

        List<Application> mine = appDAO.getByUser(saved.getId());
        assertEquals(1, mine.size());
        assertEquals("Pending", mine.get(0).getStatus());

        // admin approves -> pet becomes Adopted
        appDAO.updateStatus(mine.get(0).getId(), "Approved");
        assertEquals("Approved", appDAO.getByUser(saved.getId()).get(0).getStatus());
        assertEquals("Adopted", petDAO.search("Luna", "", "", 0).get(0).getStatus());
    }
}
