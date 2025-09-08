/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onga.quiz.game;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Prints a neat console report at the end. */
public class ReportPrinter {

    public static void printFinalReport(Player player, int totalQuestions) {
        System.out.println("========================================");
        System.out.println("              GAME REPORT               ");
        System.out.println("========================================");
        System.out.println("Player: " + player.getName());
        System.out.println("Total Questions: " + totalQuestions);
        System.out.println("Final Score: " + player.getScore());
        System.out.println("Completed at: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        System.out.println("========================================");
        System.out.println("Thanks for playing ONGA QUIZ GAME!");
    }
}