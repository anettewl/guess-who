package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.model.Character;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.view.CharacterCard;
import com.badlogic.guesswho.view.MultiPlayerView.Role;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.view.MultiPlayerView;
import com.badlogic.guesswho.view.PopUpQuitView;

import java.util.ArrayList;
import java.util.List;

public class MultiPlayerState extends State {

    private final MultiPlayerView view;

    private Role playerRole;

    private final HelpButtonController helpController;

    private final boolean SendQuestion;

    private final PopUpQuitView quitPopup;
    private final Stage quitPopupStage;

    private final FirebaseInterface FBI = GuessWho.instance.FBI;


    public MultiPlayerState(GameStateManager gsm, boolean SendQuestion, String gamePin) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        System.out.println("sendQuestion: " + this.SendQuestion);

        this.playerRole = SendQuestion ? Role.SENDER : Role.RECEIVER;
        this.view = new MultiPlayerView(playerRole, gamePin);

        this.helpController = new HelpButtonController(gsm);
        this.quitPopupStage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT));
        this.quitPopup = new PopUpQuitView(quitPopupStage);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed();
        });

        // Handles the "Quit" button press and switches to the LoginState.
        view.getQuitButtonView().setClickListener(() -> {
            quitPopup.setYesClickListener(() -> {
                GuessWho.instance.FBI.terminateGame(gamePin);
                gsm.set(new GameModeState(gsm));  // Return to menu
            });

            quitPopup.setNoClickListener(() -> {
                quitPopup.hide();
                Gdx.input.setInputProcessor(view.getStage());
            });

            quitPopup.show();
            Gdx.input.setInputProcessor(quitPopupStage);
        });

        view.getGuessButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (GuessWho.instance.getPlayer().equals("1")) {
                    GuessWho.instance.FBI.getChosenCharacter("2", gamePin, opponentsCharacter -> {
                        Gdx.app.postRunnable(() -> {
                            System.out.println("Player2"+opponentsCharacter);
                            gsm.push(new GuessCharacterState(gsm, gamePin, opponentsCharacter));
                        });
                    });
                } else if (GuessWho.instance.getPlayer().equals("2")) {
                    GuessWho.instance.FBI.getChosenCharacter("1", gamePin, opponentsCharacter -> {
                        Gdx.app.postRunnable(() -> {
                            System.out.println("Player1"+opponentsCharacter);
                            gsm.push(new GuessCharacterState(gsm, gamePin, opponentsCharacter));
                        });
                    });
                } else {
                    System.out.println("Something went wrong");
                }

            }
        });
    }



    //LOGIKK incoming

    @Override
    protected void handleInput() {

    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void render(SpriteBatch sb) {
        view.render();
        quitPopup.render();
    }

    @Override
    public void dispose() {
        view.dispose();
        quitPopup.dispose();
    }
}
