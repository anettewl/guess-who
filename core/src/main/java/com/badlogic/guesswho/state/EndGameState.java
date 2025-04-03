package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.LeaderboardButtonController;
import com.badlogic.guesswho.model.Character;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.model.CharacterModel;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.view.EndGameView;

public class EndGameState extends State {
    private final EndGameView endGameView;

    private final LeaderboardButtonController leaderboardButtonController;

    private final HelpButtonController helpButtonController;

    private CharacterManager characterManager;



    public EndGameState(GameStateManager gsm, boolean isWinner, CharacterModel character) {
        super(gsm);
        this.endGameView = new EndGameView(isWinner);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);

        if (isWinner && GuessWho.instance.getCurrentUser() != null) {
            incrementUserScore();
        }

        endGameView.getHelpButtonView().setClickListener(() -> helpButtonController.onHelpPressed());

        endGameView.getLeaderboardButtonView().setClickListener(() -> leaderboardButtonController.onLeaderboardPressed());

        Gdx.input.setInputProcessor(endGameView.getStage());

        endGameView.getNewGameButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gsm.set(new GameModeState(gsm));
            }
        });

        endGameView.getLeaderboardButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gsm.set(new LeaderboardState(gsm));
            }
        });
    }

    public EndGameState(GameStateManager gsm, boolean isWinner, String characterName) {
        super(gsm);
        this.endGameView = new EndGameView(isWinner);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);

        if (isWinner &&
            GuessWho.instance.getCurrentUser() != null &&
            GuessWho.instance.getPlayer() != null) {
            incrementUserScore();
        }

        Gdx.input.setInputProcessor(endGameView.getStage());

        endGameView.getHelpButtonView().setClickListener(() -> helpButtonController.onHelpPressed());
        endGameView.getLeaderboardButtonView().setClickListener(() -> leaderboardButtonController.onLeaderboardPressed());

        endGameView.getNewGameButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gsm.set(new GameModeState(gsm));
            }
        });

        endGameView.getLeaderboardButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gsm.set(new LeaderboardState(gsm));
            }
        });

        CharacterManager cm = new CharacterManager(false, null);
        for (Character c : cm.getAllCharacters()) {
            if (c.getName().equalsIgnoreCase(characterName)) {
                cm.setWinningCharacterCard(c);
                break;
            }
        }

        this.characterManager = cm;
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
        endGameView.render();
        characterManager.render(sb, new ShapeRenderer(),true); // CharacterManager handles its own sb.begin/end
    }


        @Override
        public void dispose() {
            // Dispose of the assets stored in the view
            endGameView.dispose();
        }

    private void incrementUserScore() {
        UserModel user = GuessWho.instance.getCurrentUser();
        int newScore = user.getScore() + 1;
        user.score = newScore; // Update local cache
        GuessWho.instance.FBI.updateUserScore(user.getUsername(), newScore);
    }
        @Override
        public void resume() {
            Gdx.input.setInputProcessor(endGameView.getStage()); // or whatever stage you're using
        }
}
