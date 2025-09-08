/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onga.quiz.game;

import java.util.Scanner;

/**
 * Core game loop. Holds an array of questions and iterates with loops.
 */
public class QuizEngine {
    private final Question[] questions; // advanced arrays: array of polymorphic Question
    private final Player player;

    public QuizEngine(Player player, Question[] questions) {
        if (player == null) throw new IllegalArgumentException("Player required");
        if (questions == null || questions.length == 0) throw new IllegalArgumentException("At least one question required");
        this.player = player;
        this.questions = questions;
    }

    public Player getPlayer() { return player; }
    public Question[] getQuestions() { return questions.clone(); }

    /** Run the quiz in the console. */
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("========================================");
            System.out.println("         ONGA QUIZ GAME (Console)       ");
            System.out.println("========================================");
            System.out.println("Hello, " + player.getName() + "! Answer by typing A, B, C, or D.\n");

            int qNum = 1;
            for (Question q : questions) {
                System.out.println("Q" + qNum + ":");
                q.print();
                String answer = scanner.nextLine();
                if (q.isCorrect(answer)) {
                    System.out.println("✅ Correct! +" + q.getPoints() + " points.\n");
                    player.addPoints(q.getPoints());
                } else {
                    // If MCQ, reveal correct letter
                    char correct = (q instanceof MultipleChoiceQuestion mcq) ? mcq.getCorrectOption() : '?';
                    System.out.println("❌ Wrong. Correct answer: " + correct + "\n");
                }
                qNum++;
            }
            ReportPrinter.printFinalReport(player, questions.length);
        }
    }
}
