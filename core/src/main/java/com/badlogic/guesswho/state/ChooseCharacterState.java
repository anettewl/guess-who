package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.HomeButtonController;

import com.badlogic.guesswho.model.Character;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.view.ChooseCharacterView;


public class ChooseCharacterState extends State {

    private final ChooseCharacterView view;
    private final HomeButtonController homeController;
    private final HelpButtonController helpController;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private final UserModel user;
    private final boolean SendQuestion;

    public ChooseCharacterState(GameStateManager gsm, String gamePin, boolean SendQuestion) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        System.out.println("sendQuestion: " + this.SendQuestion);
        this.view = new ChooseCharacterView(gamePin);
        this.helpController = new HelpButtonController(gsm);
        this.homeController = new HomeButtonController(gsm);
        this.user = GuessWho.instance.getCurrentUser();

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed();
        });


        // Handles the "Home" button press and switches to the LoginState.
        view.getHomeButtonView().setClickListener(() -> {
            homeController.onHomePressed();
        });

        view.getButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                Character chosenCharacter = view.getSelectedCharacter();
                if (chosenCharacter != null) {
                    String selectedCharacterName = chosenCharacter.getName();

                    // Save the selected character to Firebase
                    FBI.saveSelectedCharacter(gamePin, user.getUsername(), selectedCharacterName);
                    GuessWho.instance.setChosenCharacter(chosenCharacter);
                    Gdx.app.postRunnable(() -> gsm.set(new MultiPlayerState(gsm, SendQuestion, gamePin)));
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

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(view.getStage()); // or whatever stage you're using
    }



}
