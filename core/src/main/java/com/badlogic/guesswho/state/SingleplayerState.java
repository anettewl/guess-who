package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.PauseButtonController;
import com.badlogic.guesswho.model.CharacterModel;
import com.badlogic.guesswho.model.QuestionsManager;
import com.badlogic.guesswho.model.QuestionsModel;
import com.badlogic.guesswho.view.PopUpView;
import com.badlogic.guesswho.view.SingleplayerView;


public class SingleplayerState extends State {

    private final SingleplayerView view;

    private final HelpButtonController helpController;

    private final PauseButtonController pauseButtonController;

    private final FirebaseInterface FBI;

    private String selectedQuestion = null;
    private CharacterModel characterToGuess;
    private PopUpView popUpView;
    private String characterIdToGuess;
    private QuestionsManager questionsManager;

    public SingleplayerState(GameStateManager gsm) {
        super(gsm);
        this.view = new SingleplayerView();
        this.helpController = new HelpButtonController(gsm);
        this.pauseButtonController = new PauseButtonController(gsm);
        this.questionsManager = new QuestionsManager();
        FBI = GuessWho.instance.FBI;
        popUpView = new PopUpView();



        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(helpController::onHelpPressed);


        // Handles the "Pause" button press and switches to the LoginState.
        view.getPauseButtonView().setClickListener(pauseButtonController::onPausePressed);

        // Set up the listener for the "Send" button click.
        view.getGuessButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gsm.push(new GuessCharacterState(gsm, null, characterToGuess));
                System.out.println(characterToGuess.getName());
            }
        });
        setRandomCharacter();
        answerQuestion();

    }

    /**
     * Sets up the character to guess for this session by fetching a random character
     */
    private void setRandomCharacter() {
        FBI.getRandomCharacter((character) -> {
            if (character != null) {
                characterToGuess = character;
                System.out.println("Character to guess: " + characterToGuess.getName());
            } else {
                System.err.println("Failed to load character to guess.");
            }
        });

        FBI.getQuestions(questions -> {
            questionsManager.setQuestions(questions);
            view.setQuestions(questionsManager.getAll()); // give View the questions
        });
    }



    /**
     * Set up the listener for the "Send" button click. When the button is clicked,
     * the selected question is retrieved from the view. If a question is selected,
     * and a character to guess is available, the question is matched against the
     * character's questions. The result is displayed in a popup.
     * Remove the matched question from the list of questions.
     */
    private void answerQuestion() {
        view.getSendButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                selectedQuestion = view.getSelectedQuestion();

                if (selectedQuestion != null && characterToGuess != null) {
                    QuestionsModel matched = questionsManager.findByText(selectedQuestion);

                    if (matched != null) {
                        boolean result = characterToGuess.questionMatch(matched);

                        System.out.println("Match result: " + result);
                        System.out.println("Character to guess: " + characterToGuess.getName());

                        String message = result ? "Yes" : "No";
                        view.getPopupView().showPopup(message, result);

                        questionsManager.remove(matched);

                        view.setQuestions(questionsManager.getAll());
                    }
                }
            }
        });
    }




    @Override
    protected void handleInput() {
        //handle input here
    }

    @Override
    public void update(float dt) {
        handleInput();
    }

    @Override
    public void render(SpriteBatch sb) {
        view.render();

    }

    @Override
    public void dispose() {

        view.dispose();
    }
}
