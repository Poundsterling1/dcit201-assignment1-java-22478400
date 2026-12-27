// Name: Hafiz Abdul Rahman | Student ID: 22478400 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lab moved to Friday."));
        service.add(new SmsNotification("0559876543", "Reminder: ".repeat(20)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your DCIT 201 results are now available on the portal."));
        service.add(new EmailNotification("student.ug.edu", "This address has no at sign."));
        service.add(new PushNotification("tok_abc12345", "New notice posted."));
        service.add(new PushNotification("tok_1", "This token is too short."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 09:00");
    }
}
