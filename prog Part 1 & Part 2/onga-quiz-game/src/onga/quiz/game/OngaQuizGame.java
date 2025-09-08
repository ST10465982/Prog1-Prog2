/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package onga.quiz.game;

import java.util.Scanner;

public class OngaQuizGame {

    // Build a small question bank using arrays (can add more easily)
    private static Question[] buildQuestions() {
        return new Question[] {
            new MultipleChoiceQuestion(
                "Which keyword is used for inheritance in Java?",
                new String[] {"A) implements", "B) extends", "C) inherits", "D) super"},
                'B', 10),

            new MultipleChoiceQuestion(
                "What is the index of the first element in a Java array?",
                new String[] {"A) 0", "B) 1", "C) -1", "D) depends on JVM"},
                'A', 10),

            new MultipleChoiceQuestion(
                "Which access modifier enforces the strongest information hiding?",
                new String[] {"A) public", "B) protected", "C) default", "D) private"},
                'D', 10),

            new MultipleChoiceQuestion(
                "Choose a valid way to create an int array of length 5.",
                new String[] {"A) int[5] a;", "B) int a = new int[5];", "C) int[] a = new int[5];", "D) array<int> a(5);"},
                'C', 10),

            new MultipleChoiceQuestion(
                "Which method is the program entry point in a Java console app?",
                new String[] {"A) start()", "B) run()", "C) main(String[] args)", "D) init()"},
                'C', 10)
        };
    }

    public static void main(String[] args) {
        System.out.println("Welcome to ONGA QUIZ GAME!");
        System.out.print("Enter your name: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        Player player = new Player(name);
        Question[] questions = buildQuestions();

        QuizEngine engine = new QuizEngine(player, questions);
        engine.run();
    }
}