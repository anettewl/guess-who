package com.badlogic.guesswho;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.guesswho.model.GamePinModel;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.state.ChooseCharacterState;
import com.badlogic.guesswho.state.CreateGameState;
import com.badlogic.guesswho.state.EndGameState;
import com.badlogic.guesswho.state.GameModeState;
import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.HowToState;
import com.badlogic.guesswho.state.JoinGameState;
import com.badlogic.guesswho.state.LoginState;
import com.badlogic.guesswho.state.MultiPlayerState;
import com.badlogic.guesswho.state.StartGameState;
import com.badlogic.guesswho.state.PauseState;
import com.badlogic.guesswho.view.HowToView;
import com.badlogic.guesswho.view.PauseStateView;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class GuessWho extends ApplicationAdapter {

    public static final int WIDTH = 1080;
    public static final int HEIGHT = 2400;

    public static final String TITLE = "Guess who";
    public static GuessWho instance;
    private GameStateManager gsm;
    private SpriteBatch batch;

    public FirebaseInterface FBI;
    private UserModel currentUser;

    private String gamePin;

    public GuessWho(FirebaseInterface FBI){
        this.FBI = FBI;
        instance = this;

    }

    public void setCurrentUser(UserModel user) {
        this.currentUser = user;
    }

    public UserModel getCurrentUser() {
        return currentUser;
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        gsm = new GameStateManager();
        gsm.push(new LoginState(gsm));
//         FBI.SomeFunction();
//         FBI.FirebaseTest();
    }

    @Override
    public void render() {
        ScreenUtils.clear(Color.valueOf("FFE5E2"));
        gsm.update(Gdx.graphics.getDeltaTime());
        gsm.render(batch);
    }

    @Override
    public void dispose() {
        batch.dispose();
    }

    public void setGamePin(String gamePin) {
        this.gamePin = gamePin;
    }

    public String getGamePin() {
        return gamePin;
    }
}
