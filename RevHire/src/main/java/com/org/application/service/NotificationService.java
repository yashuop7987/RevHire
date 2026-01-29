package com.org.application.service;

import com.org.application.dao.JobApplicationDao;
import com.org.application.dao.JobApplicationDaoImpl;
import com.org.application.dao.NotificationDao;
import com.org.application.dao.NotificationDaoImpl;
import com.org.application.model.JobApplication;
import com.org.application.model.Notification;

import java.util.List;

public class NotificationService {

    private NotificationDao notificationDao = new NotificationDaoImpl();

    public void notifyUser(int userId, String message) {
        notificationDao.saveNotification(userId, message);
    }

    public List<Notification> getUserNotifications(int userId) {
        return notificationDao.getNotificationsByUser(userId);
    }

}
