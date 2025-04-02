package com.badlogic.guesswho.state;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.PauseButtonController;
import com.badlogic.guesswho.model.Character;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.view.CharacterCard;
import com.badlogic.guesswho.view.MultiPlayerView.Role;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.view.MultiPlayerView;

import java.util.ArrayList;
import java.util.List;

public class MultiPlayerState extends State {

    private final MultiPlayerView view;

    private final Role playerRole;

    private final HelpButtonController helpController;

    private final PauseButtonController pauseButtonController;
    private final boolean SendQuestion;


    public MultiPlayerState(GameStateManager gsm, boolean SendQuestion, String gamePin) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        System.out.println("sendQuestion: " + this.SendQuestion);
        this.playerRole = SendQuestion ? Role.SENDER : Role.RECEIVER;
        this.view = new MultiPlayerView(playerRole, gamePin);
        this.helpController = new HelpButtonController(gsm);
        this.pauseButtonController = new PauseButtonController(gsm);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed();
        });

        // Handles the "Pause" button press and switches to the LoginState.
        view.getPauseButtonView().setClickListener(() -> {
            pauseButtonController.onPausePressed();
        });

        view.getGuessButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
//                gsm.push(new GuessCharacterState(gsm));
            }
        });
    }

    @Override
    protected void handleInput() {

    }

    @Override
    public void update(float dt) {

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
