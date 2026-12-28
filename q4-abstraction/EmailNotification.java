// Name: Kumadey Aurelia Esenam
// Student ID: 22438158
// Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message){
        super(recipient,message);
    }

    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public boolean isValidRecipient(){
        return getRecipient().contains("@") && getRecipient().lastIndexOf(".") > getRecipient().indexOf("@");
    }

    @Override
    public double getCost() {
        return 0.00;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}