//Agyemang Raphael Duah
//22488710
//Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your exam timetable has been released on the portal."));
        service.add(new PushNotification("tok_ab12cd34", "New notice from the faculty."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new SmsNotification("0551234567", "Reminder: register your courses. ".repeat(6)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n%n", total);

        service.scheduleAll("2027-01-11 08:00");
    }
}
