/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onga.quiz.game;

public abstract class Question {
    private final String prompt;
    private final int points;

    protected Question(String prompt, int points) {
        this.prompt = prompt;
        this.points = points;
    }

    public String getPrompt() {
        return prompt;
    }

    public int getPoints() {
        return points;
    }

    /** Implemented by subclasses to check correctness. */
    public abstract boolean isCorrect(String userAnswer);

    /** Show the question on console (may include options). */
    public abstract void print();
}