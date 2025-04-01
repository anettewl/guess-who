package com.badlogic.guesswho.model;

import java.util.ArrayList;
import java.util.List;


/**
 * Manager for questions.
 */
public class QuestionsManager {
    private final List<QuestionsModel> questions = new ArrayList<>();

    // Set array of questions to be used in the game
    public void setQuestions(List<QuestionsModel> newQuestions) {
        questions.clear();
        questions.addAll(newQuestions);
    }

    // Get all questions
    public List<QuestionsModel> getAll() {
        return new ArrayList<>(questions);
    }

    // Find the question in database by text (selected question) and return it
    public QuestionsModel findByText(String questionText) {
        for (QuestionsModel q : questions) {
            if (q.getQuestion().equals(questionText)) {
                return q;
            }
        }
        return null;
    }

    // Remove question after being asked
    public void remove(QuestionsModel question) {
        questions.remove(question);
    }
}

