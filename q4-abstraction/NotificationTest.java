// Name: Joel Nii Nortey Adumuah | Student ID: 22468767 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures begin on Monday"));
        service.add(new EmailNotification("student@ug.edu.gh", "Your results are ready"));
        service.add(new PushNotification("tok_abc12345", "Assignment due Friday"));
        service.add(new SmsNotification("12345", "This should fail"));
        service.add(new SmsNotification("0209876543", "Exams start soon. ".repeat(10)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-15 08:00");
    }
}