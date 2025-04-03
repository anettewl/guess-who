package com.badlogic.guesswho;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.guesswho.model.Character;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.state.GameStateManager;
import com.badlogic.guesswho.state.LoginState;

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

    private Character chosenCharacter;

    private String player;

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

    public void setChosenCharacter(Character chosenCharacter){
        this.chosenCharacter = chosenCharacter;
    }

    public Character getChosenCharacter() {
        return chosenCharacter;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public String getPlayer() {
        return player;
    }
}
