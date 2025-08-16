import java.util.*;

public class GamificationApp {

    static Map<String, Integer> points = new HashMap<>();
    static Map<String, String> badges = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== GAMIFICATION APP ===");
            System.out.println("1. Add Student Points");
            System.out.println("2. Check Badges");
            System.out.println("3. Show Leaderboard");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1 -> addPointsMenu();
                case 2 -> checkBadgesMenu();
                case 3 -> showLeaderboard();
                case 4 -> {
                    running = false;
                    System.out.println("Exiting program...");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void addPointsMenu() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter points to add: ");
        int score;
        try {
            score = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid points.");
            return;
        }
        addPoints(name, score);
    }

    static void checkBadgesMenu() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        checkBadges(name);
    }

    static void addPoints(String student, int score) {
        points.put(student, points.getOrDefault(student, 0) + score);
        System.out.println(student + " earned " + score + " points. Total: " + points.get(student));
    }

    static void checkBadges(String student) {
        int score = points.getOrDefault(student, 0);
        if (score >= 50) {
            badges.put(student, "Achiever Badge");
            System.out.println(student + " unlocked the Achiever Badge!");
        } else {
            System.out.println(student + " has no badge yet. Keep earning points!");
        }
    }

    static void showLeaderboard() {
        if (points.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }

        System.out.println("\n--- Leaderboard ---");
        points.entrySet()
              .stream()
              .sorted((a, b) -> b.getValue() - a.getValue())
              .forEach(entry -> {
                  String badge = badges.getOrDefault(entry.getKey(), "No Badge");
                  System.out.println(entry.getKey() + " - " + entry.getValue() + " pts (" + badge + ")");
              });
    }
}
