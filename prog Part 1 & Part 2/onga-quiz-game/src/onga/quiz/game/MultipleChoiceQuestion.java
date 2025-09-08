/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onga.quiz.game;


import java.util.Arrays;

/**
 * A Multiple Choice Question (MCQ) using arrays.
 * Options are stored in a String[] and we return a defensive copy (encapsulation).
 */
public class MultipleChoiceQuestion extends Question {
    private final String[] options;    // e.g., {"A) ...", "B) ...", ...}
    private final char correctOption;  // 'A', 'B', 'C', 'D'

    public MultipleChoiceQuestion(String prompt, String[] options, char correctOption, int points) {
        super(prompt, points);
        if (options == null || options.length < 2 || options.length > 6)
            throw new IllegalArgumentException("Options must be between 2 and 6.");
        this.options = Arrays.copyOf(options, options.length);
        char upper = Character.toUpperCase(correctOption);
        if (upper < 'A' || upper >= ('A' + options.length))
            throw new IllegalArgumentException("Correct option must match one of the provided options.");
        this.correctOption = upper;
    }

    /** Defensive copy to preserve information hiding. */
    public String[] getOptions() {
        return Arrays.copyOf(options, options.length);
    }

    public char getCorrectOption() {
        return correctOption;
    }

    @Override
    public boolean isCorrect(String userAnswer) {
        if (userAnswer == null || userAnswer.isBlank()) return false;
        char ans = Character.toUpperCase(userAnswer.trim().charAt(0));
        return ans == correctOption;
    }

    @Override
    public void print() {
        System.out.println(getPrompt());
        for (String opt : options) {
            System.out.println("   " + opt);
        }
        System.out.print("Your choice (A/B/C/...): ");
    }
}