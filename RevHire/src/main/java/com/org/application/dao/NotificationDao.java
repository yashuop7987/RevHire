package com.org.application.dao;

import com.org.application.model.Notification;

import java.util.List;

public interface NotificationDao {
    public void saveNotification(int userId, String message);
    public List<Notification> getNotificationsByUser(int userId);
    public void markAsRead(int notificationId);
}
