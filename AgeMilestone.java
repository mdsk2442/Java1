import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class AgeMilestones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your birth year (yyyy): ");
        int year = sc.nextInt();
        System.out.print("Enter your birth month (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter your birth day (1-31): ");
        int day = sc.nextInt();

        LocalDate dob = LocalDate.of(year, month, day);
        LocalDate today = LocalDate.now();

        long daysOld = ChronoUnit.DAYS.between(dob, today);
        Period age = Period.between(dob, today);

        System.out.println("\nYou are " + daysOld + " days old.");
        System.out.println("Which is " + age.getYears() + " years, " + age.getMonths() + " months, and " + age.getDays() + " days.\n");

        int[] milestones = {1000, 5000, 10000, 15000, 20000, 25000};
        for (int m : milestones) {
            LocalDate milestoneDate = dob.plusDays(m);
            if (milestoneDate.isBefore(today)) {
                System.out.println("✅ You passed " + m + " days old on " + milestoneDate);
            } else {
                System.out.println("🎯 You will reach " + m + " days old on " + milestoneDate);
            }
        }

        sc.close();
    }
}
