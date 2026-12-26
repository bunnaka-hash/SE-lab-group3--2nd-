package edu.itc.library.service;

import edu.itc.library.domain.Member;
import edu.itc.library.domain.Notification;
import edu.itc.library.domain.NotificationChannel;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final List<NotificationChannel> channels;

    public NotificationService(List<NotificationChannel> channels) {
        this.channels = List.copyOf(channels);
    }

    public void notify(Member member, Notification notification) {
        NotificationChannel channel = channels.stream()
                .filter(candidate -> candidate.supports(member.contactPreference()))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No notification channel supports " + member.contactPreference()));
        channel.send(member, notification);
    }
}
