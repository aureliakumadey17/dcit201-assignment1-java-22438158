// Name: Kumadey Aurelia Esenam
// Student ID: 22438158
// Question 4

public class NotificationTest {
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        SmsNotification sms = new SmsNotification(
                "0241411553", "Hello, this is a new text.");

        SmsNotification longSms = new SmsNotification(
                "0241411553","This is a long SMS message that is more than one hundred and sixty characters. It is used to check whether the system can take accurate charges for more than one SMS message.");

        EmailNotification email = new EmailNotification(
                "jaquansah@gmail.com", "Your package will be delivered soon.");

        PushNotification push = new PushNotification(
                "tok_411553818", "You have a new notification.");

        SmsNotification invalidSms = new SmsNotification(
                "12345", "This recipient is invalid.");

        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        double totalCost = service.sendAll();

        System.out.println("Total Cost: GHS " + totalCost);

        service.scheduleAll("2026-12-28 10:00");
    }
}