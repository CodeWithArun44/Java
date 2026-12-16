class Notification {
    protected String recipient;
    protected String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Sending notification to " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    private String subject;
    private boolean attachment;

    EmailNotification(String recipient, String message, String subject,
                      boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification other) {
        this(other.recipient, other.message, other.subject, other.attachment);
    }

    @Override
    void send() {
        System.out.println("\\nEMAIL");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    private String phoneNumber;
    private int characterLimit;

    SMSNotification(String recipient, String message, String phoneNumber,
                    int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    SMSNotification(SMSNotification other) {
        this(other.recipient, other.message, other.phoneNumber, other.characterLimit);
    }

    @Override
    void send() {
        String shortened = message.length() > characterLimit
            ? message.substring(0, characterLimit) : message;
        System.out.println("\\nSMS");
        System.out.println("Sending to " + recipient + " (" + phoneNumber + ")");
        System.out.println("Message: " + shortened);
    }
}

class PushNotification extends Notification {
    private String deviceId;
    private String priority;

    PushNotification(String recipient, String message, String deviceId,
                     String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification other) {
        this(other.recipient, other.message, other.deviceId, other.priority);
    }

    @Override
    void send() {
        System.out.println("\\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class Q9_NotificationService {
    public static void main(String[] args) {
        String recipient = "Alex";
        String message = "Your order has been shipped and will arrive tomorrow.";

        EmailNotification email =
            new EmailNotification(recipient, message, "Order Update", true);
        SMSNotification sms =
            new SMSNotification(recipient, message, "9876543210", 25);
        PushNotification push =
            new PushNotification(recipient, message, "DEVICE-123", "High");

        // Copy constructors preserve the channel-specific fields.
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}
