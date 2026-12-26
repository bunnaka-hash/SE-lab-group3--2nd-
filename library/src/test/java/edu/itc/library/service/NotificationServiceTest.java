package edu.itc.library.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.itc.library.domain.ContactPreference;
import edu.itc.library.domain.Email;
import edu.itc.library.domain.Member;
import edu.itc.library.domain.Notification;
import edu.itc.library.domain.NotificationChannel;
import edu.itc.library.domain.Student;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

class NotificationServiceTest {
    private final Member member = new Student(
            "M-1", "Ann", new Email("ann@itc.edu"), ContactPreference.EMAIL, "S-1001", "SE");
    private final Notification notification = new Notification("Due soon", "Return your book.");

    @Test
    void routesNotificationToChannelForMemberPreference() {
        AtomicReference<Notification> sent = new AtomicReference<>();
        NotificationChannel channel = new NotificationChannel() {
            @Override
            public boolean supports(ContactPreference preference) {
                return preference == ContactPreference.EMAIL;
            }

            @Override
            public void send(Member recipient, Notification message) {
                assertEquals(member, recipient);
                sent.set(message);
            }
        };

        new NotificationService(List.of(channel)).notify(member, notification);

        assertEquals(notification, sent.get());
    }

    @Test
    void reportsWhenNoChannelSupportsPreference() {
        NotificationChannel channel = new NotificationChannel() {
            @Override
            public boolean supports(ContactPreference preference) {
                return false;
            }

            @Override
            public void send(Member recipient, Notification message) {
                throw new AssertionError("Unsupported channel must not be called");
            }
        };

        assertThrows(IllegalStateException.class,
                () -> new NotificationService(List.of(channel)).notify(member, notification));
    }
}
