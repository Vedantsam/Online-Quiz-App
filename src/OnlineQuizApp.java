import java.util.*;

// Class to represent a single quiz question
class Question {
    private String questionText;
    private List<String> options;
    private int correctAnswer; // Index of correct answer (0-based)

    public Question(String questionText, List<String> options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public boolean isCorrect(int answer) {
        return answer == correctAnswer;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
}

// Class to store quiz results
class QuizResult {
    private String userName;
    private int totalQuestions;
    private int correctAnswers;
    private int wrongAnswers;
    private double percentage;
    private List<Integer> userAnswers;

    public QuizResult(String userName, int totalQuestions, int correctAnswers, List<Integer> userAnswers) {
        this.userName = userName;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.wrongAnswers = totalQuestions - correctAnswers;
        this.percentage = (correctAnswers * 100.0) / totalQuestions;
        this.userAnswers = userAnswers;
    }

    public void displayResults() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           QUIZ RESULTS");
        System.out.println("=".repeat(50));
        System.out.println("Student Name: " + userName);
        System.out.println("Total Questions: " + totalQuestions);
        System.out.println("Correct Answers: " + correctAnswers);
        System.out.println("Wrong Answers: " + wrongAnswers);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("=".repeat(50));

        if (percentage >= 80) {
            System.out.println("Grade: Excellent! 🌟");
        } else if (percentage >= 60) {
            System.out.println("Grade: Good! 👍");
        } else if (percentage >= 40) {
            System.out.println("Grade: Average. Keep practicing! 📚");
        } else {
            System.out.println("Grade: Needs improvement. Try again! 💪");
        }
        System.out.println("=".repeat(50));
    }

    public List<Integer> getUserAnswers() {
        return userAnswers;
    }
}

// Main Quiz Application class
class QuizApp {
    private List<Question> questions;
    private Scanner scanner;
    private String userName;

    public QuizApp() {
        questions = new ArrayList<>();
        scanner = new Scanner(System.in);
        loadQuestions();
    }

    // Load quiz questions
    private void loadQuestions() {
        questions.add(new Question(
                "What is the capital of France?",
                Arrays.asList("A. London", "B. Berlin", "C. Paris", "D. Madrid"),
                2
        ));

        questions.add(new Question(
                "Which planet is known as the Red Planet?",
                Arrays.asList("A. Venus", "B. Mars", "C. Jupiter", "D. Saturn"),
                1
        ));

        questions.add(new Question(
                "Who painted the Mona Lisa?",
                Arrays.asList("A. Vincent van Gogh", "B. Pablo Picasso", "C. Leonardo da Vinci", "D. Michelangelo"),
                2
        ));

        questions.add(new Question(
                "What is the largest ocean on Earth?",
                Arrays.asList("A. Atlantic Ocean", "B. Indian Ocean", "C. Arctic Ocean", "D. Pacific Ocean"),
                3
        ));

        questions.add(new Question(
                "In which year did World War II end?",
                Arrays.asList("A. 1943", "B. 1944", "C. 1945", "D. 1946"),
                2
        ));

        questions.add(new Question(
                "What is the smallest prime number?",
                Arrays.asList("A. 0", "B. 1", "C. 2", "D. 3"),
                2
        ));

        questions.add(new Question(
                "Which programming language is known as the 'mother of all languages'?",
                Arrays.asList("A. Java", "B. C", "C. Python", "D. Assembly"),
                1
        ));

        questions.add(new Question(
                "What is the chemical symbol for Gold?",
                Arrays.asList("A. Go", "B. Gd", "C. Au", "D. Ag"),
                2
        ));
    }

    // Start the quiz
    public void startQuiz() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("      WELCOME TO THE ONLINE QUIZ APP!");
        System.out.println("=".repeat(50));

        System.out.print("\nEnter your name: ");
        userName = scanner.nextLine();

        System.out.println("\nHello " + userName + "! Get ready for the quiz.");
        System.out.println("Instructions:");
        System.out.println("- There are " + questions.size() + " questions");
        System.out.println("- Enter your answer (0-3) for A, B, C, or D");
        System.out.println("- Press Enter to continue...");
        scanner.nextLine();

        List<Integer> userAnswers = new ArrayList<>();
        int score = 0;

        // Display questions one by one
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\n" + "-".repeat(50));
            System.out.println("Question " + (i + 1) + " of " + questions.size());
            System.out.println("-".repeat(50));
            System.out.println(q.getQuestionText());

            List<String> options = q.getOptions();
            for (String option : options) {
                System.out.println(option);
            }

            int answer = getValidAnswer();
            userAnswers.add(answer);

            if (q.isCorrect(answer)) {
                score++;
            }
        }

        // Display results
        QuizResult result = new QuizResult(userName, questions.size(), score, userAnswers);
        result.displayResults();

        // Show review option
        showReview(result);
    }

    // Get valid answer input
    private int getValidAnswer() {
        int answer = -1;
        while (answer < 0 || answer > 3) {
            System.out.print("\nYour answer (0 for A, 1 for B, 2 for C, 3 for D): ");
            try {
                answer = scanner.nextInt();
                if (answer < 0 || answer > 3) {
                    System.out.println("Invalid input! Please enter 0, 1, 2, or 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear buffer
            }
        }
        scanner.nextLine(); // Clear buffer
        return answer;
    }

    // Show review of answers
    private void showReview(QuizResult result) {
        System.out.print("\nWould you like to review your answers? (yes/no): ");
        String choice = scanner.nextLine().toLowerCase();

        if (choice.equals("yes") || choice.equals("y")) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("           ANSWER REVIEW");
            System.out.println("=".repeat(50));

            List<Integer> userAnswers = result.getUserAnswers();
            char[] letters = {'A', 'B', 'C', 'D'};

            for (int i = 0; i < questions.size(); i++) {
                Question q = questions.get(i);
                int userAnswer = userAnswers.get(i);
                int correctAnswer = q.getCorrectAnswer();

                System.out.println("\nQuestion " + (i + 1) + ": " + q.getQuestionText());
                System.out.println("Your answer: " + letters[userAnswer] + " - " +
                        q.getOptions().get(userAnswer).substring(3));
                System.out.println("Correct answer: " + letters[correctAnswer] + " - " +
                        q.getOptions().get(correctAnswer).substring(3));

                if (userAnswer == correctAnswer) {
                    System.out.println("Status: ✓ CORRECT");
                } else {
                    System.out.println("Status: ✗ WRONG");
                }
            }
            System.out.println("\n" + "=".repeat(50));
        }
    }

    public void close() {
        scanner.close();
    }
}

// Main class
public class OnlineQuizApp {
    public static void main(String[] args) {
        QuizApp quiz = new QuizApp();
        quiz.startQuiz();
        quiz.close();

        System.out.println("\nThank you for taking the quiz! Goodbye! 👋");
    }
}