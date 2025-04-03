package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.model.GamePinModel;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.utils.GamePinCallback;
import com.badlogic.guesswho.view.CreateGameView;
import com.badlogic.guesswho.view.LoginView;
import com.badlogic.guesswho.view.StartGameView;


public class StartGameState extends State {
    private final StartGameView view;
    private final CreateGameView createGameView;
    private final LeaderboardButtonController leaderboardButtonController;
    private final HelpButtonController helpButtonController;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private final LoginView loginView;
    private final UserModel user;
    private boolean SendQuestion;


    public StartGameState(GameStateManager gsm) {
        super(gsm);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new StartGameView();
        this.loginView = new LoginView();
        this.user = GuessWho.instance.getCurrentUser();
        this.createGameView = new CreateGameView();

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed();
        });

        // Handles the "Leaderboard" button press and switches to the LeaderboardState.
        view.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardButtonController.onLeaderboardPressed();
        });

        // Let the stage handle input events
        Gdx.input.setInputProcessor(view.getStage());

        // Add button listeners to handle user actions:
        view.getCreateButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                SendQuestion = true;
                // Handle "Create" button logic here.
                FBI.generateUniqueGamePin(new GamePinCallback() {
                    @Override
                    public void onPinGenerated(String gamePin) {
                        GamePinModel gamePinModel = new GamePinModel(gamePin);
                        createGameView.setGameCode(gamePin);
                        FBI.createGameSession(gamePin, user.getUsername());
                        System.out.println("Game Pin: " + gamePinModel.getGamePin());

                        Gdx.app.postRunnable(() -> gsm.set(new CreateGameState(gsm, gamePin, SendQuestion)));
                    }

                    @Override
                    public void onError(String error) {
                        System.out.println("Error: " + error);
                    }
                });
            }
        });

        view.getJoinButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                SendQuestion = false;
                // Handle "Join" button logic here.
                // Example: gsm.set(new JoinGameState(gsm));
                gsm.set(new JoinGameState(gsm, SendQuestion));
            }
        });
    }

    @Override
    protected void handleInput() {
        // If you had any manual input handling outside of scene2d,
        // you would do it here.
    }

    @Override
    public void update(float dt) {
        // Update logic
        handleInput();

        // Update the stage within the view
        view.update(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        // Delegate all rendering to the view
        view.render();
    }

    @Override
    public void dispose() {
        // Dispose resources in the view
        view.dispose();
    }

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(view.getStage()); // or whatever stage you're using
    }
}
