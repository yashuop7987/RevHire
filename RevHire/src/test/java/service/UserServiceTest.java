package service;



import com.org.application.dao.UserDaoImpl;
import com.org.application.exception.UserNameAlreadyExists;
import com.org.application.model.User;
import com.org.application.service.UserService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for UserService using JUnit 5 and Mockito
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("UserService Tests")
class UserServiceTest {

    @Mock
    private UserDaoImpl userDAO;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp() {
        // Initialize test data before each test
        testUser = new User();
        testUser.setUserId(1);
        testUser.setEmail("test@example.com");
        testUser.setUsername("testuser");
        testUser.setPassword("password123");
        testUser.setUserRole("JOB_SEEKER");
        testUser.setSecurityQuestion("What is your pet's name?");
        testUser.setSecurityAnswer("Fluffy");
    }

    @AfterEach
    void tearDown() {
        // Clean up after each test if needed
        testUser = null;
    }

    // ==================== REGISTER TESTS ====================

    @Test
    @DisplayName("Should register user successfully when username is unique")
    void testRegisterSuccess() {
        // Arrange
        String email = "newuser@example.com";
        String username = "newuser";
        String password = "securePass123";
        String role = "JOB_SEEKER";
        String question = "Favorite color?";
        String answer = "Blue";

        when(userDAO.isUsernameExists(username)).thenReturn(false);
        when(userDAO.register(any(User.class))).thenReturn(1);

        // Act
        int userId = userService.register(email, username, password, role, question, answer);

        // Assert
        assertEquals(1, userId);
        verify(userDAO, times(1)).isUsernameExists(username);
        verify(userDAO, times(1)).register(any(User.class));
    }

    @Test
    @DisplayName("Should throw UserNameAlreadyExists when username exists")
    void testRegisterUsernameExists() {
        // Arrange
        String username = "existinguser";
        when(userDAO.isUsernameExists(username)).thenReturn(true);

        // Act & Assert
        assertThrows(UserNameAlreadyExists.class, () -> {
            userService.register("email@test.com", username, "pass", "JOB_SEEKER", "q", "a");
        });

        verify(userDAO, times(1)).isUsernameExists(username);
        verify(userDAO, never()).register(any(User.class));
    }

    @Test
    @DisplayName("Should handle registration with all required fields")
    void testRegisterWithAllFields() {
        // Arrange
        when(userDAO.isUsernameExists(anyString())).thenReturn(false);
        when(userDAO.register(any(User.class))).thenReturn(5);

        // Act
        int result = userService.register(
                "test@email.com",
                "testuser",
                "password",
                "EMPLOYER",
                "Security question?",
                "Answer"
        );

        // Assert
        assertEquals(5, result);
        verify(userDAO).register(argThat(user ->
                user.getEmail().equals("test@email.com") &&
                        user.getUsername().equals("testuser") &&
                        user.getUserRole().equals("EMPLOYER")
        ));
    }

    // ==================== LOGIN TESTS ====================

    @Test
    @DisplayName("Should login successfully with valid credentials")
    void testLoginSuccess() {
        // Arrange
        String username = "testuser";
        String password = "password123";
        when(userDAO.login(username, password)).thenReturn(testUser);

        // Act
        User result = userService.login(username, password);

        // Assert
        assertNotNull(result);
        assertEquals(username, result.getUsername());
        assertEquals("JOB_SEEKER", result.getUserRole());
        verify(userDAO, times(1)).login(username, password);
    }

    @Test
    @DisplayName("Should return null for invalid credentials")
    void testLoginInvalidCredentials() {
        // Arrange
        String username = "testuser";
        String password = "wrongpassword";
        when(userDAO.login(username, password)).thenReturn(null);

        // Act
        User result = userService.login(username, password);

        // Assert
        assertNull(result);
        verify(userDAO, times(1)).login(username, password);
    }

    @Test
    @DisplayName("Should handle login with null username")
    void testLoginNullUsername() {
        // Arrange
        when(userDAO.login(null, "password")).thenReturn(null);

        // Act
        User result = userService.login(null, "password");

        // Assert
        assertNull(result);
    }

    // ==================== PASSWORD RESET TESTS ====================

    @Test
    @DisplayName("Should reset password successfully with correct security answer")
    void testResetPasswordSuccess() {
        // Arrange
        String username = "testuser";
        String answer = "Fluffy";
        String newPassword = "newPassword123";

        when(userDAO.verifySecurityAnswer(username, answer)).thenReturn(true);
        doNothing().when(userDAO).resetPassword(username, newPassword);

        // Act
        boolean result = userService.resetPasswordUsingSecurityQuestion(username, answer, newPassword);

        // Assert
        assertTrue(result);
        verify(userDAO, times(1)).verifySecurityAnswer(username, answer);
        verify(userDAO, times(1)).resetPassword(username, newPassword);
    }

    @Test
    @DisplayName("Should fail to reset password with incorrect security answer")
    void testResetPasswordIncorrectAnswer() {
        // Arrange
        String username = "testuser";
        String wrongAnswer = "WrongAnswer";
        String newPassword = "newPassword123";

        when(userDAO.verifySecurityAnswer(username, wrongAnswer)).thenReturn(false);

        // Act
        boolean result = userService.resetPasswordUsingSecurityQuestion(username, wrongAnswer, newPassword);

        // Assert
        assertFalse(result);
        verify(userDAO, times(1)).verifySecurityAnswer(username, wrongAnswer);
        verify(userDAO, never()).resetPassword(anyString(), anyString());
    }

    // ==================== CHANGE PASSWORD TESTS ====================

    @Test
    @DisplayName("Should change password successfully with correct old password")
    void testChangePasswordSuccess() {
        // Arrange
        int userId = 1;
        String oldPassword = "oldPassword";
        String newPassword = "newPassword123";

        when(userDAO.verifyOldPassword(userId, oldPassword)).thenReturn(true);
        doNothing().when(userDAO).changePassword(userId, newPassword);

        // Act
        boolean result = userService.changePassword(userId, oldPassword, newPassword);

        // Assert
        assertTrue(result);
        verify(userDAO, times(1)).verifyOldPassword(userId, oldPassword);
        verify(userDAO, times(1)).changePassword(userId, newPassword);
    }

    @Test
    @DisplayName("Should fail to change password with incorrect old password")
    void testChangePasswordIncorrectOldPassword() {
        // Arrange
        int userId = 1;
        String wrongOldPassword = "wrongPassword";
        String newPassword = "newPassword123";

        when(userDAO.verifyOldPassword(userId, wrongOldPassword)).thenReturn(false);

        // Act
        boolean result = userService.changePassword(userId, wrongOldPassword, newPassword);

        // Assert
        assertFalse(result);
        verify(userDAO, times(1)).verifyOldPassword(userId, wrongOldPassword);
        verify(userDAO, never()).changePassword(anyInt(), anyString());
    }

    @Test
    @DisplayName("Should handle multiple password change attempts")
    void testMultiplePasswordChanges() {
        // Arrange
        int userId = 1;
        when(userDAO.verifyOldPassword(userId, "pass1")).thenReturn(true);
        when(userDAO.verifyOldPassword(userId, "pass2")).thenReturn(false);

        // Act
        boolean firstAttempt = userService.changePassword(userId, "pass1", "newPass");
        boolean secondAttempt = userService.changePassword(userId, "pass2", "newPass");

        // Assert
        assertTrue(firstAttempt);
        assertFalse(secondAttempt);
        verify(userDAO, times(1)).changePassword(userId, "newPass");
    }

    // ==================== EDGE CASES & ERROR HANDLING ====================

    @Test
    @DisplayName("Should handle empty username registration")
    void testRegisterEmptyUsername() {
        // Arrange
        when(userDAO.isUsernameExists("")).thenReturn(false);
        when(userDAO.register(any(User.class))).thenReturn(1);

        // Act
        int result = userService.register("email@test.com", "", "pass", "ROLE", "q", "a");

        // Assert
        assertEquals(1, result);
    }

    @Test
    @DisplayName("Should verify DAO interactions for successful registration")
    void testRegisterDAOInteractions() {
        // Arrange
        String username = "newuser";
        when(userDAO.isUsernameExists(username)).thenReturn(false);
        when(userDAO.register(any(User.class))).thenReturn(10);

        // Act
        userService.register("email@test.com", username, "pass", "ROLE", "q", "a");

        // Assert
        verify(userDAO).isUsernameExists(username);
        verify(userDAO).register(argThat(user ->
                user.getUsername().equals(username) &&
                        user.getEmail().equals("email@test.com")
        ));
        verifyNoMoreInteractions(userDAO);
    }
}
