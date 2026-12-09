package test.dao;

import dao.UserDAO;
import model.user;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class UserDAOTest {

     UserDAO dao = new UserDAO();

    @Test
    void getUserByIdShouldReturnUser()throws Exception {

        user user = dao.getUserbyID(2);
        assertNotNull(user);
        assertEquals(2,user.getUserId());
    }

    @Test
    void emailShouldExist()throws Exception {

        boolean result =dao.emailExists("tumelo@gmail.com");
        assertTrue(result);
    }

    @Test
    void emailShouldNotExist()throws Exception {

        UserDAO dao = new UserDAO();boolean result = dao.emailExists( "doesnotexist@gmail.com");
        assertFalse(result);
    }

    @Test
    void loginShouldSucceed()throws Exception {

        user user = dao.loginUser("tumelo@gmail.com", "99887744");
        assertNotNull(user);
    }

    @Test
    void loginShouldFail()throws Exception {

        user user = dao.loginUser("fake@gmail.com","9999");
        assertNull(user);
    }

    @Test
    void getAllUsersShouldReturnList()throws Exception {
        user result = dao.getAllUser(2);
        assertNotNull(result);
        assertEquals(2, result.getUserId());
    }
}