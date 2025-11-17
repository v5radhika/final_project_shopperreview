package com.shopperreview.service;

import com.shopperreview.entity.User;
import com.shopperreview.repository.UserRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository repo;

    @InjectMocks
    private UserService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterSuccess() {
        User u = new User("john", "j@e.com", "pass");

        when(repo.existsByUsername("john")).thenReturn(false);
        when(repo.existsByEmail("j@e.com")).thenReturn(false);
        when(repo.save(any(User.class))).thenReturn(u);

        User saved = service.register(u);

        assertNotNull(saved);
        assertNotEquals("pass", saved.getPassword()); // encoded
    }

    @Test
    void testRegisterDuplicateUsername() {
        when(repo.existsByUsername("john")).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> service.register(new User("john", "a@b.com", "pass")));
    }
}
