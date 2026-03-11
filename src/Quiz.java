import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        final int MAX_INDEXES = 20;

        do {
            String username = askUsername();
            int numQuestions = askNumQuestions();
            char category = askCategory();

            String fileName = getFileName(category);

            String[] questionsQuiz = new String[MAX_INDEXES];
            String[] answersQuiz = new String[MAX_INDEXES];
            readQuestionsAndAnswers(fileName, questionsQuiz, answersQuiz);

            int[] randomIndex = getRandomIndex(numQuestions);

            int correctAnswers = 0;
            int wrongAnswers = 0;

            for (int i = 0; i < numQuestions; i++) {
                int idx = randomIndex[i];
                String question = questionsQuiz[idx];
                String[] parts = question.split("\n");

                System.out.println("\nQuestion " + (i + 1) + ": " + parts[0]);
                String options = parts[1];
                System.out.println(options.replace(" b) ", "\nb) ").replace(" c) ", "\nc) "));

                char userAnswer = askAnswer();
                if (userAnswer == answersQuiz[idx].charAt(0)) {
                    System.out.println("Correct!");
                    correctAnswers++;
                } else {
                    System.out.println("Incorrect :(");
                    wrongAnswers++;
                }
            }

            double percentage = ((double) correctAnswers / numQuestions) * 100;
            generatePercentageMessage(percentage, category);
            generateTxtFile(username, category, correctAnswers, wrongAnswers, percentage);
        } while (playAgain());
    }

    private static String getFileName(char category) {
        String fileName;
        if (category == 'c') {
            fileName = "src/files/quizCat.txt";
        } else {
            fileName = "src/files/quizDog.txt";
        }
        return fileName;
    }

    public static int[] getRandomIndex(int numQuestions) {
        int[] indexes = new int[numQuestions];
        boolean[] used = new boolean[20];

        for (int i = 0; i < numQuestions; i++) {
            int randomIndex;
            do {
                randomIndex = (int) (Math.random() * 20);
            } while (used[randomIndex]);

            used[randomIndex] = true;
            indexes[i] = randomIndex;
        }
        return indexes;
    }

    public static void generateTxtFile(String username, char category, int correctAnswers, int wrongAnswers, double percentage) {
        String fileName = "src/files/scoreData.txt";
        String scoreInfo = "Username: " + username + "\nCategory: " + category +
                "\nCorrect answers: " + correctAnswers + "\nIncorrect answers: " + wrongAnswers +
                "\nPercentage: " + String.format("%.2f", percentage) + "%" + "\nDate: " + LocalDate.now() +
                "\nTime: " + LocalTime.now() + System.lineSeparator() + System.lineSeparator();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(scoreInfo);
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }

    public static void generatePercentageMessage(double percentage, char category) {
        String formattedPercentage = String.format("%.2f", percentage);

        if (percentage == 100) {
            switch (category) {
                case 'c':
                    System.out.println(formattedPercentage + " PURRcent! Amazing!");
                    break;
                case 'd':
                    System.out.println(formattedPercentage + " %! Wof-wof-wof, amazing!");
                    break;
            }
        } else if (percentage >= 67 && percentage <= 99) {
            switch (category) {
                case 'c':
                    System.out.println(formattedPercentage + " PURRCENT, meow-meow!");
                    break;
                case 'd':
                    System.out.println(formattedPercentage + " %, wof-wof!");
                    break;
            }
        } else if (percentage >= 34 && percentage <= 66) {
            switch (category) {
                case 'c':
                    System.out.println(formattedPercentage + " %, meow");
                    break;
                case 'd':
                    System.out.println(formattedPercentage + " %, wof");
                    break;
            }
        } else {
            switch (category) {
                case 'c':
                    System.out.println(formattedPercentage + " %, kitty will be sad, keep practicing!");
                    break;
                case 'd':
                    System.out.println(formattedPercentage + " %, dog will be sad, keep practicing!");
                    break;
            }
        }
    }

    public static boolean playAgain() {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = false;
        char answer;

        do {
            System.out.print("Would you like to play again? (y/n): ");
            answer = scanner.next().toLowerCase().charAt(0);

            if (answer != 'y' && answer != 'n') {
                System.out.println("Invalid answer. Try again.");
            }
        } while (answer != 'y' && answer != 'n');

        if (answer == 'y') {
            playAgain = true;
            System.out.println("Let's play again!");
        } else {
            System.out.println("Thanks for playing!");
        }
        return playAgain;
    }

    public static void readQuestionsAndAnswers(String fileName, String[] questions, String[] answers) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            int index = 0;
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");

                questions[index] = parts[0].replace("\\n", "\n");
                answers[index] = parts[1];
                index++;
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }

    public static char askAnswer() {
        Scanner input = new Scanner(System.in);
        char answer;
        do {
            System.out.print("Your answer (a, b or c): ");
            answer = input.next().toLowerCase().charAt(0);
            if (answer != 'a' && answer != 'b' && answer != 'c') {
                System.out.println("Invalid answer, try again");
            }
        } while (answer != 'a' && answer != 'b' && answer != 'c');
        return answer;
    }

    public static String askUsername() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your username: ");
        String username = input.nextLine();
        return username;
    }

    public static char askCategory() {
        Scanner sc = new Scanner(System.in);
        String input;
        char category = ' ';
        do {
            System.out.print("Enter your category/topic (c - cat, d - dog): ");
            input = sc.nextLine();

            if (input.length() == 1) {
                category = input.toLowerCase().charAt(0);

                if (category != 'c' && category != 'd') {
                    System.out.println("Invalid category input");
                }
            } else {
                System.out.println("Only one character allowed.");
            }

        } while (category != 'c' && category != 'd');
        return category;
    }

    public static int askNumQuestions() {
        Scanner input = new Scanner(System.in);
        int num = 0;
        boolean valid = false;
        do {
            try {
                System.out.print("Enter number of questions (Minimum 5 and maximum 20!): ");
                num = input.nextInt();
                if (num >= 5 && num <= 20) {
                    valid = true;
                } else {
                    System.out.println("Invalid number!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input!");
                input.nextLine();
            }
        } while (!valid);
        return num;
    }
}