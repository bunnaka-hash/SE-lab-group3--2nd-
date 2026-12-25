package edu.itc.library.domain;

public interface NotificationChannel {
    boolean supports(ContactPreference pref);

    void send(Member to, Notification n);
}
