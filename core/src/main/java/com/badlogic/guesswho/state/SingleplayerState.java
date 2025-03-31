package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.PauseButtonController;
import com.badlogic.guesswho.view.SingleplayerView;


public class SingleplayerState extends State {

    private final SingleplayerView view;

    private final HelpButtonController helpController;

    private final PauseButtonController pauseButtonController;

    private final FirebaseInterface FBI;

    private String selectedQuestion = null;

    public SingleplayerState(GameStateManager gsm, FirebaseInterface firebase) {
        super(gsm);
        this.view = new SingleplayerView();
        this.helpController = new HelpButtonController(gsm);
        this.pauseButtonController = new PauseButtonController(gsm);
        FBI = firebase;

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(helpController::onHelpPressed);


        // Handles the "Pause" button press and switches to the LoginState.
        view.getPauseButtonView().setClickListener(pauseButtonController::onPausePressed);

        FBI.getQuestions(view::setQuestions);

        view.getSendButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                selectedQuestion = view.getSelectedQuestion();
                if (selectedQuestion != null) {
                    System.out.println(selectedQuestion);
                }
            }
        });

        view.getGuessButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                System.out.println("Ready to guess");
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
