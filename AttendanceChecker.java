// PROGRAM 2 - TUTORIAL 3 
import java.util.Scanner;

public class AttendanceChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Array to store attendance for 7 days
        int[] attendance = new int[7];
        int totalDays = 7;
        int presentDays = 0;

        // 2. Take input for each day (1 = Present, 0 = Absent)
        System.out.println("Enter attendance for " + totalDays + " days (1 = Present, 0 = Absent):");
        for (int i = 0; i < totalDays; i++) {
            attendance[i] = sc.nextInt();
        }

        // 3. Count total present days using a for loop + if statement
        for (int i = 0; i < totalDays; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        // 4. Calculate attendance percentage
        double percentage = (presentDays * 100.0) / totalDays;
        System.out.println("Present Days: " + presentDays + " / " + totalDays);
        System.out.println("Attendance Percentage: " + percentage + "%");

        // 5. Check eligibility using if-else
        if (percentage >= 75.0) {
            System.out.println("Eligible for Exam");
        } else {
            System.out.println("Not Eligible");
        }

        sc.close();
    }
}
