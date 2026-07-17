package com.cms.service;

import com.cms.entity.Notification;
import com.cms.entity.User;
import com.cms.repository.NotificationRepository;
import com.cms.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService notificationService;

    private User user;
    private Notification notification;

    @BeforeEach
    void setUp() {

        user = new User();
        user.setId(1L);
        user.setFullName("John Doe");
        user.setEmail("john@test.com");

        notification = new Notification();
        notification.setId(1L);
        notification.setMessage("Complaint status updated.");
        notification.setRead(false);
        notification.setUser(user);
    }

    @Test
    void testCreateNotification() {

        when(notificationRepository.save(any(Notification.class)))
                .thenReturn(notification);

        Notification saved =
                notificationService.createNotification(notification);

        assertNotNull(saved);
        assertEquals("Complaint status updated.", saved.getMessage());
    }

    @Test
    void testGetNotificationsByUser() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(notificationRepository.findByUser(user))
                .thenReturn(Arrays.asList(notification));

        assertEquals(
                1,
                notificationService.getNotificationsByUser(1L).size()
        );
    }

    @Test
    void testMarkNotificationAsRead() {

        when(notificationRepository.findById(1L))
                .thenReturn(Optional.of(notification));

        when(notificationRepository.save(any(Notification.class)))
                .thenReturn(notification);

        Notification updated =
                notificationService.markAsRead(1L);

        assertTrue(updated.isRead());
    }

    @Test
    void testCountUnreadNotifications() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(notificationRepository.countByUserAndIsReadFalse(user))
                .thenReturn(3L);

        long count =
                notificationService.countUnreadNotifications(1L);

        assertEquals(3L, count);
    }

    @Test
    void testDeleteNotification() {

        when(notificationRepository.findById(1L))
                .thenReturn(Optional.of(notification));

        notificationService.deleteNotification(1L);

        verify(notificationRepository, times(1))
                .delete(notification);
    }

    @Test
    void testNotificationNotFound() {

        when(notificationRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {

            notificationService.markAsRead(100L);

        });
    }

}