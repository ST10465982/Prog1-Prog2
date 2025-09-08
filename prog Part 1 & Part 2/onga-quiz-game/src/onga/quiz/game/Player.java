/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onga.quiz.game;

public class Player {
    private String name;
    private int score;

    public Player(String name) {
        this.name = (name == null || name.isBlank()) ? "Player" : name.trim();
        this.score = 0;
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name != null && !name.isBlank()) this.name = name.trim();
    }

    public int getScore() { return score; }
    public void addPoints(int points) {
        if (points > 0) this.score += points;
    }
}