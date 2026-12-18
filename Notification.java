public class Notification {

    String recipient;
    String message;
    String channel;

    // Email details
    String subject;
    boolean attachment;

    // SMS details
    String phoneNumber;
    int characterLimit;

    // Push details
    String deviceId;
    String priority;

    // Constructor
    Notification(String recipient, String message, String channel,
                 String subject, boolean attachment,
                 String phoneNumber, int characterLimit,
                 String deviceId, String priority) {

        this.recipient = recipient;
        this.message = message;
        this.channel = channel;
        this.subject = subject;
        this.attachment = attachment;
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy notification to another channel
    Notification copyNotification(String newChannel) {

        return new Notification(
            recipient, message, newChannel,
            subject, attachment,
            phoneNumber, characterLimit,
            deviceId, priority
        );
    }

    // Display notification
    void send() {

        System.out.println("\n" + channel + " Notification");
        System.out.println("Recipient: " + recipient);

        if (channel.equalsIgnoreCase("Email")) {

            System.out.println("Subject: " + subject);
            System.out.println("Attachment: " + attachment);
            System.out.println("Message: " + message);

        }
        else if (channel.equalsIgnoreCase("SMS")) {

            System.out.println("Phone Number: " + phoneNumber);

            String smsMessage = message;

            if (message.length() > characterLimit) {
                smsMessage = message.substring(0, characterLimit);
            }

            System.out.println("Message: " + smsMessage);
            System.out.println("Character Limit: " + characterLimit);

        }
        else if (channel.equalsIgnoreCase("Push")) {

            System.out.println("Device ID: " + deviceId);
            System.out.println("Priority: " + priority);
            System.out.println("Message: " + message);
        }

        System.out.println("--------------------------");
    }

    public static void main(String[] args) {

        Notification n1 = new Notification(
            "Ravi",
            "Your order has been successfully delivered. Thank you!",
            "Email",
            "Order Delivery",
            true,
            "9876543210",
            30,
            "DEVICE101",
            "High"
        );

        // Send through Email
        n1.send();

        // Create copies for SMS and Push
        Notification n2 = n1.copyNotification("SMS");
        Notification n3 = n1.copyNotification("Push");

        // Send through SMS
        n2.send();

        // Send through Push
        n3.send();
    }
}