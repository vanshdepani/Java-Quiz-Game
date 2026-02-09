import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = { "How many planets are there in our solar system?",
                "Who is known as the father of computer?",
                "What is the main function of an router?",
                "Which part of the computer is considered the brain?",
                "What was the first programming language?" };

        String[][] options = { { "1. Six", "2. Seven", "3. Eight", "4. Nine" },
                { "1. Steve Jobs", "2. Charles Babbage", "3. Alan Turing", "4. Bill Gates" },
                { "1. Storing Files", "2. Encrypting Data", "3. Directing Internet Traffic",
                        "4. Managing Directories" },
                { "1. CPU", "2. Monitor", "3. Keyboard", "4. GPU" },
                { "1. COBOL", "2. C", "3. Assembly", "4. Fortran" } };

        int[] answers = { 3, 2, 3, 1, 4 };

        int score = 0;
        int guess;

        System.out.println("*************************");
        System.out.println("Welcome to the Quiz Game!");
        System.out.println("*************************");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }
            System.out.println("********************");
            System.out.print("Enter your guess : ");
            guess = sc.nextInt();
            System.out.println("********************");

            if (guess <= options[0].length) {
                if (guess == answers[i]) {
                    score++;
                    System.out.println("      CORRECT!      ");
                    System.out.println("********************");
                } else {
                    System.out.println("       WRONG!       ");
                    System.out.println("********************");
                }
            } else {
                System.out.println("   Invalid Option   ");
                System.out.println("********************");
            }
        }

        System.out.println("You have scored " + score + " out of " + questions.length);

        sc.close();
    }
}
