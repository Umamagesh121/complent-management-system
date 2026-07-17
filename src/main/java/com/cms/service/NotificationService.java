package com.cms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cms.entity.Notification;
import com.cms.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;


    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }


    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }


    public Optional<Notification> getNotificationById(Long id) {
        return notificationRepository.findById(id);
    }


    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserId(userId);
    }


    public List<Notification> getUnreadNotifications() {
        return notificationRepository.findByIsReadFalse();
    }


    public List<Notification> getUserUnreadNotifications(Long userId) {
        return notificationRepository.findByUserIdAndIsReadFalse(userId);
    }


    public Notification saveNotification(Notification notification) {
        return notificationRepository.save(notification);
    }


    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }

}