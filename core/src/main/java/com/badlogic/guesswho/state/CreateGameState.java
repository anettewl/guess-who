package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.model.GamePinModel;
import com.badlogic.guesswho.view.CreateGameView;
import com.badlogic.guesswho.view.LoginView;



public class CreateGameState extends State{
    private final CreateGameView view;
    private final LeaderboardButtonController leaderboardButtonController;
    private final HelpButtonController helpButtonController;
    private final String gamePin;
    private boolean SendQuestion;

    public CreateGameState(GameStateManager gsm, String gamePin, boolean SendQuestion) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new CreateGameView();
        this.gamePin = gamePin;
        System.out.println("sendQuestion: " + this.SendQuestion);
        // Set the game code in the view
        view.setGameCode(gamePin);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed();
        });

        // Handles the "Leaderboard" button press and switches to the LeaderboardState.
        view.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardButtonController.onLeaderboardPressed();
        });

        // Set input processor to the stage from the view
        Gdx.input.setInputProcessor(view.getStage());

        // Add a listener to the continue button
        view.getSharedPinCheckBox().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                boolean isChecked = view.getSharedPinCheckBox().isChecked();
                view.enableStartButton(isChecked);  // Enable or disable the start button
            }
        });

        view.getStartButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                String gameCode = view.getGameCode();
                GuessWho.instance.setPlayer("1");

                Gdx.app.postRunnable(() -> {
                    Gdx.input.setInputProcessor(null); // Clear input processor
                    gsm.set(new ChooseCharacterState(gsm, gamePin, SendQuestion));
                });
            }
        });
    }

    public void setGameCode(GamePinModel code) {
        //TODO: Generate game code
        //view.setGameCode(code);
    }

    @Override
    public void handleInput() {
        // No manual checks needed if Scene2D UI handles everything
    }

    @Override
    public void update(float dt) {
        handleInput();
        view.update(dt);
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
