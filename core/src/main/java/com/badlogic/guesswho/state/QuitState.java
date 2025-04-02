package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.PauseStateView;
import com.badlogic.guesswho.view.PopUpQuitView;

public class QuitState extends State {

    private final PopUpQuitView quitPopup;

    public QuitState(GameStateManager gsm) {
        super(gsm);
        Stage stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT));
        quitPopup = new PopUpQuitView(stage);

        //State thisState = gsm.push(new SingleplayerState(gsm));

        quitPopup.setYesClickListener(() -> gsm.set(new GameModeState(gsm)));
        // No -> Return to the previous state (pop this state)
        quitPopup.setNoClickListener(() -> {
            quitPopup.hide();               // Hide the popup
            gsm.pop();                      // Remove QuitState
        });


        quitPopup.show();
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    protected void handleInput() {

    }

    @Override
    public void render(SpriteBatch sb) {
        quitPopup.render(); // Handles its own stage
    }

    @Override
    public void dispose() {
        quitPopup.dispose();
    }

    @Override
    public void update(float dt) {}

}
