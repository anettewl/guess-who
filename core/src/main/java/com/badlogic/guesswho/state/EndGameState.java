package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.view.EndGameView;

public class EndGameState extends State {
    private final EndGameView endGameView;

    private final LeaderboardButtonController leaderboardButtonController;

    private final HelpButtonController helpButtonController;



    public EndGameState(GameStateManager gsm, boolean isWinner) {
        super(gsm);
        this.endGameView = new EndGameView(isWinner);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);


        // Handles the "Help" button press and switches to the LoginState.
        endGameView.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed();
        });

        // Handles the "Leaderboard" button press and switches to the LeaderboardState.
        endGameView.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardButtonController.onLeaderboardPressed();
        });

        // Let the stage handle input events
        Gdx.input.setInputProcessor(endGameView.getStage());

        // Handle multiplayer button press
        endGameView.getNewGameButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                //TODO: Switch to gameModeState
                gsm.set(new GameModeState(gsm));
            }
        });

        // Handle singleplayer button press
        endGameView.getLeaderboardButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                //TODO: Switch to leaderboardState
                gsm.set(new LeaderboardState(gsm));
            }
        });

    }

        @Override
        public void handleInput() {
            // If you still need manual input checks:
            if (Gdx.input.justTouched()) {
                Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
                camera.unproject(touchPos);
                // Optionally check coordinates
            }
        }

        @Override
        public void update(float dt) {
            handleInput();
            // Update the View’s stage
            endGameView.update(dt);
        }

        @Override
        public void render(SpriteBatch sb) {
            // Delegate rendering to the LaunchView
            endGameView.render();
        }


        @Override
        public void dispose() {
            // Dispose of the assets stored in the view
            endGameView.dispose();
        }

        @Override
        public void resume() {
            Gdx.input.setInputProcessor(endGameView.getStage()); // or whatever stage you're using
        }
}
