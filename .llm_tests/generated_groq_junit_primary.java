package com.wissensalt.test.sar;

import com.wissensalt.test.sar.AppAuditorAware;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AppAuditorAwareTest {

    @Mock
    private Authentication authentication;

    @Mock
    private SecurityContextHolder securityContextHolder;

    @InjectMocks
    private AppAuditorAware appAuditorAware;

    @BeforeEach
    public void setup() {
        when(securityContextHolder.getContext()).thenReturn(new SecurityContext());
        when(securityContextHolder.getContext().getAuthentication()).thenReturn(authentication);
    }

    @Test
    public void testGetCurrentAuditor_AuthenticatedUser() {
        // Arrange
        String expectedUserName = "fauzi.knightmaster.achmad@gmail.com";
        when(authentication.getName()).thenReturn(expectedUserName);

        // Act
        Optional<String> actualUserName = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals(expectedUserName, actualUserName.get());
    }

    @Test
    public void testGetCurrentAuditor_UnauthenticatedUser() {
        // Arrange
        when(authentication.getName()).thenThrow(new RuntimeException("Authentication failed"));

        // Act
        Optional<String> actualUserName = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("PUBLIC_USER", actualUserName.get());
    }

    @Test
    public void testGetCurrentAuditor_NullAuthentication() {
        // Arrange
        when(securityContextHolder.getContext()).thenReturn(null);

        // Act
        Optional<String> actualUserName = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("PUBLIC_USER", actualUserName.get());
    }

    @Test
    public void testGetCurrentAuditor_NullAuthenticationName() {
        // Arrange
        when(authentication.getName()).thenReturn(null);

        // Act
        Optional<String> actualUserName = appAuditorAware.getCurrentAuditor();

        // Assert
        assertEquals("PUBLIC_USER", actualUserName.get());
    }

    private static class SecurityContext {
        public Authentication getAuthentication() {
            return null;
        }
    }
}