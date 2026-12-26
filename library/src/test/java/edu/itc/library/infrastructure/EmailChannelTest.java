package edu.itc.library.infrastructure;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import edu.itc.library.domain.ContactPreference;
import edu.itc.library.domain.Email;
import edu.itc.library.domain.Member;
import edu.itc.library.domain.Notification;
import edu.itc.library.domain.Student;
import org.junit.jupiter.api.Test;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

class EmailChannelTest {
    private final JavaMailSender mailSender = mock(JavaMailSender.class);
    private final EmailChannel channel = new EmailChannel(mailSender);

    @Test
    void supportsEmailPreference() {
        assertTrue(channel.supports(ContactPreference.EMAIL));
    }

    @Test
    void doesNotSupportSmsPreference() {
        assertFalse(channel.supports(ContactPreference.SMS));
    }

    @Test
    void sendsNotificationToMemberEmail() {
        Member recipient = new Student(
                "M-1", "Ann", new Email("ann@itc.edu"), ContactPreference.EMAIL, "S-1001", "SE");
        Notification notification = new Notification("Due soon", "Return your book.");

        channel.send(recipient, notification);

        verify(mailSender).send(org.mockito.ArgumentMatchers.argThat((SimpleMailMessage message) ->
                message.getTo()[0].equals("ann@itc.edu")
                        && message.getSubject().equals("Due soon")
                        && message.getText().equals("Return your book.")));
    }
}
