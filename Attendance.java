// PROGRAM 2 - TUTORIAL 3 
import java.util.Scanner;

public class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[7];
        int totalDays = 7;
        int presentDays = 0;

        System.out.println("Enter attendance for " + totalDays + " days (1 = Present, 0 = Absent):");
        for (int i = 0; i < totalDays; i++) {
            attendance[i] = sc.nextInt();
        }

        for (int i = 0; i < totalDays; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        double percentage = (presentDays * 100.0) / totalDays;
        System.out.println("Present Days: " + presentDays + " / " + totalDays);
        System.out.println("Attendance Percentage: " + percentage + "%");

        if (percentage >= 75.0) {
            System.out.println("Eligible for Exam");
        } else {
            System.out.println("Not Eligible");
        }

        sc.close();
    }
}
