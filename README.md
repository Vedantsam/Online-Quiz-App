# Online Quiz App - README

## 📚 Project Description

A console-based Online Quiz Application built in Java that allows users to take multiple-choice quizzes, get instant feedback, and review their answers. The application features input validation, score calculation, and detailed result analysis.

## 🎯 Features

- **Multiple Choice Questions**: 8 pre-loaded questions covering various topics
- **Input Validation**: Ensures users enter valid answers (0-3)
- **Automatic Scoring**: Real-time score calculation
- **Performance Grading**: Percentage-based grade system
- **Answer Review**: Option to review correct and incorrect answers
- **User-Friendly Interface**: Clean, formatted console output

## 📁 Project Structure

```
OnlineQuizApp.java
├── Question class          (Stores question data and validation)
├── QuizResult class        (Manages results and display)
├── QuizApp class           (Main quiz logic and flow)
└── OnlineQuizApp class     (Entry point)
```

## 🔧 Classes Overview

### 1. **Question Class**
- Stores question text, options list, and correct answer index
- Method: `isCorrect(int answer)` - validates user's answer

### 2. **QuizResult Class**
- Stores user name, score, and statistics
- Calculates percentage and assigns grades
- Method: `displayResults()` - shows formatted results

### 3. **QuizApp Class**
- Manages quiz initialization and flow
- Loads questions into a `List<Question>`
- Handles user input and scoring
- Provides answer review functionality

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line/terminal access

### Compilation
```bash
javac OnlineQuizApp.java
```

### Execution
```bash
java OnlineQuizApp
```

## 📊 Sample Output

```
==================================================
      WELCOME TO THE ONLINE QUIZ APP!
==================================================

Enter your name: Vedant

Hello John Doe! Get ready for the quiz.
Instructions:
- There are 8 questions
- Enter your answer (0-3) for A, B, C, or D
- Press Enter to continue...

--------------------------------------------------
Question 1 of 8
--------------------------------------------------
What is the capital of France?
A. London
B. Berlin
C. Paris
D. Madrid

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 2

--------------------------------------------------
Question 2 of 8
--------------------------------------------------
Which planet is known as the Red Planet?
A. Venus
B. Mars
C. Jupiter
D. Saturn

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 1

--------------------------------------------------
Question 3 of 8
--------------------------------------------------
Who painted the Mona Lisa?
A. Vincent van Gogh
B. Pablo Picasso
C. Leonardo da Vinci
D. Michelangelo

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 2

--------------------------------------------------
Question 4 of 8
--------------------------------------------------
What is the largest ocean on Earth?
A. Atlantic Ocean
B. Indian Ocean
C. Arctic Ocean
D. Pacific Ocean

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 3

--------------------------------------------------
Question 5 of 8
--------------------------------------------------
In which year did World War II end?
A. 1943
B. 1944
C. 1945
D. 1946

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 2

--------------------------------------------------
Question 6 of 8
--------------------------------------------------
What is the smallest prime number?
A. 0
B. 1
C. 2
D. 3

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 2

--------------------------------------------------
Question 7 of 8
--------------------------------------------------
Which programming language is known as the 'mother of all languages'?
A. Java
B. C
C. Python
D. Assembly

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 0

--------------------------------------------------
Question 8 of 8
--------------------------------------------------
What is the chemical symbol for Gold?
A. Go
B. Gd
C. Au
D. Ag

Your answer (0 for A, 1 for B, 2 for C, 3 for D): 2

==================================================
           QUIZ RESULTS
==================================================
Student Name: John Doe
Total Questions: 8
Correct Answers: 7
Wrong Answers: 1
Percentage: 87.50%
==================================================
Grade: Excellent! 🌟
==================================================

Would you like to review your answers? (yes/no): yes

==================================================
           ANSWER REVIEW
==================================================

Question 1: What is the capital of France?
Your answer: C - Paris
Correct answer: C - Paris
Status: ✓ CORRECT

Question 2: Which planet is known as the Red Planet?
Your answer: B - Mars
Correct answer: B - Mars
Status: ✓ CORRECT

Question 3: Who painted the Mona Lisa?
Your answer: C - Leonardo da Vinci
Correct answer: C - Leonardo da Vinci
Status: ✓ CORRECT

Question 4: What is the largest ocean on Earth?
Your answer: D - Pacific Ocean
Correct answer: D - Pacific Ocean
Status: ✓ CORRECT

Question 5: In which year did World War II end?
Your answer: C - 1945
Correct answer: C - 1945
Status: ✓ CORRECT

Question 6: What is the smallest prime number?
Your answer: C - 2
Correct answer: C - 2
Status: ✓ CORRECT

Question 7: Which programming language is known as the 'mother of all languages'?
Your answer: A - Java
Correct answer: B - C
Status: ✗ WRONG

Question 8: What is the chemical symbol for Gold?
Your answer: C - Au
Correct answer: C - Au
Status: ✓ CORRECT

==================================================

Thank you for taking the quiz! Goodbye! 👋
```

## 🎓 Grading System

| Percentage | Grade |
|------------|-------|
| 80% - 100% | Excellent! 🌟 |
| 60% - 79%  | Good! 👍 |
| 40% - 59%  | Average. Keep practicing! 📚 |
| 0% - 39%   | Needs improvement. Try again! 💪 |

## 🛠️ Customization

### Adding More Questions

Edit the `loadQuestions()` method in the `QuizApp` class:

```java
questions.add(new Question(
    "Your question here?",
    Arrays.asList("A. Option 1", "B. Option 2", "C. Option 3", "D. Option 4"),
    correctAnswerIndex  // 0 for A, 1 for B, 2 for C, 3 for D
));
```

### Modifying Grading Criteria

Edit the percentage thresholds in the `displayResults()` method of the `QuizResult` class.

## ⚠️ Error Handling

- **Invalid Input**: The app validates that answers are between 0-3
- **Non-numeric Input**: Catches `InputMismatchException` and prompts user again
- **Buffer Management**: Properly clears scanner buffer to prevent input issues

## 📝 Deliverables Met

✅ Java classes for quiz questions and results  
✅ List of questions with options  
✅ Accept and validate user answers  
✅ Score calculation and display  
✅ Additional features: Review, grading, and formatted output

## 👨‍💻 Author

Created as a mini project for learning Java OOP concepts and console-based application development.


---

**Happy Quizzing! 🎉**
