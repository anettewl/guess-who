package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.controller.BackButtonController;
import com.badlogic.guesswho.controller.HomeButtonController;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.model.CharacterModel;
import com.badlogic.guesswho.view.GuessCharacterView;

public class GuessCharacterState  extends State {
    private final GuessCharacterView view;
    private final HomeButtonController homeController;
    private final BackButtonController backController;

    private final CharacterModel correctCharacter;

    public GuessCharacterState(GameStateManager gsm, String gamePin, CharacterModel character) {
        super(gsm);
        this.view = new GuessCharacterView(gamePin);
        this.backController = new BackButtonController(gsm);
        this.homeController = new HomeButtonController(gsm);
        this.correctCharacter = character;

        // Handles the "Back" button press.
        view.getBackButtonView().setClickListener(backController::onBackButtonPressed);

        // Handles the "Home" button press and switches to the LoginState.
        view.getHomeButtonView().setClickListener(homeController::onHomePressed);

        view.getButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (view.getSelectedCharacter().getName().equals(character.getName())) {
                    gsm.set(new EndGameState(gsm,true, character.getName()));
                } else {
                    view.getPopupView().showPopup("You guessed the \nwrong character", false,3f);

                }
            }
        });
    }

    public GuessCharacterState(GameStateManager gsm, String gamePin, String characterName) {
        super(gsm);
        this.view = new GuessCharacterView(gamePin);
        this.backController = new BackButtonController(gsm);
        this.homeController = new HomeButtonController(gsm);
        this.correctCharacter = null;

        // Handles the "Back" button press.
        view.getBackButtonView().setClickListener(backController::onBackButtonPressed);

        // Handles the "Home" button press and switches to the LoginState.
        view.getHomeButtonView().setClickListener(homeController::onHomePressed);

        view.getButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (view.getSelectedCharacter().getName().equals(characterName)) {
                    gsm.set(new EndGameState(gsm,true, characterName));
                } else {
                    view.getPopupView().showPopup("You guessed the \nwrong character", false,3f);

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
