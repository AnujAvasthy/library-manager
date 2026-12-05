import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String title = "Java Boy";
        String author = "Anuj Avasthy";
        double price = 250.60;
        int totalCopies = 20;
        boolean isAvailable = true;
        int daysBorrowed = 20;
        boolean overdue = isOverdue(daysBorrowed);
        System.out.println("Is book overdue " + overdue);
        int fine = calculateFine(daysBorrowed);
        System.out.println("Fine is = " + fine);
        System.out.println("Hello World!");
        var date = new Date();
        System.out.println(date);
        System.out.println(title + "By " + author + " Price = " + price + " Total Copies " + totalCopies + " Available = " + isAvailable );

    }

    static boolean isOverdue(int daysBorrowed) {
        if(daysBorrowed > 14){
            return  true;
        } else {
            return false;
        }
    }

    static int calculateFine(int daysBorrowed){
        if(daysBorrowed <= 14){
            return 0;
        } else {
            return (daysBorrowed-14)*5;
        }

    }
}