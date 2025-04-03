package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.utils.JoinGameCallback;
import com.badlogic.guesswho.view.JoinGameView;

public class JoinGameState extends State {


    private final JoinGameView view;

    private final LeaderboardButtonController leaderboardButtonController;

    private final HelpButtonController helpButtonController;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private final boolean SendQuestion;

    public JoinGameState(GameStateManager gsm, boolean SendQuestion) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new JoinGameView();
        System.out.println("sendQuestion: " + this.SendQuestion);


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
        view.getJoinButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                GuessWho.instance.setPlayer("2");
                String gameCode = view.getGameCodeField().getText();
                System.out.println("Game code: " + gameCode);
                // Clear out any old error message
                view.hideErrorMessage();

                if (gameCode != null && !gameCode.trim().isEmpty()) {
                    // If username is valid, go to next state:
                    // TODO: Connect to backend
//                    gsm.set(new GameModeState(gsm));
                    FBI.joinGameSession(gameCode, GuessWho.instance.getCurrentUser().getUsername(), new JoinGameCallback() {
                        @Override
                        public void onSuccess() {
                            Gdx.app.postRunnable(() -> gsm.set(new ChooseCharacterState(gsm, gameCode, SendQuestion)));
                        }

                        @Override
                        public void onError(String errorMessage) {
                            Gdx.app.postRunnable(() -> view.showErrorMessage(errorMessage));
                        }
                    });

                } else {
                    // Otherwise show error
                    view.showErrorMessage("The game code you entered\n is not valid");
                }

            }
        });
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
