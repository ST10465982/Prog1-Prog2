/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package onga.quiz.game;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class QuizEngineTest {

    private MultipleChoiceQuestion sample;

    @Before
    public void setUp() {
        sample = new MultipleChoiceQuestion(
            "Test Q?",
            new String[] {"A) a", "B) b", "C) c"},
            'A', 5);
    }

    @Test
    public void correctAnswerGivesPoints() {
        Player p = new Player("Given");
        Question[] qs = new Question[] { sample };
        QuizEngine engine = new QuizEngine(p, qs);

        assertTrue(qs[0].isCorrect("a"));
        if (qs[0].isCorrect("a")) {
            p.addPoints(qs[0].getPoints());
        }
        assertEquals(5, p.getScore());
    }

    @Test
    public void wrongAnswerGivesZero() {
        Player p = new Player("Given");
        Question[] qs = new Question[] { sample };

        assertFalse(qs[0].isCorrect("B"));
        assertEquals(0, p.getScore());
    }

    @Test
    public void defensiveCopyProtectsOptions() {
        String[] opts = sample.getOptions();
        opts[0] = "HACK"; // Try to modify
        assertNotEquals("HACK", sample.getOptions()[0]); // Should remain unchanged
    }

    @Test(expected = IllegalArgumentException.class)
    public void engineRequiresAtLeastOneQuestion() {
        Player p = new Player("G");
        new QuizEngine(p, new Question[] {}); // Should throw exception
    }
}
