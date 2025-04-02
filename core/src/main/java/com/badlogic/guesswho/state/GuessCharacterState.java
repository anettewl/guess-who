package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.HomeButtonController;
import com.badlogic.guesswho.view.GuessCharacterView;

public class GuessCharacterState  extends State {
    private final GuessCharacterView view;
    private final HomeButtonController homeController;
    private final HelpButtonController helpController;

    public GuessCharacterState(GameStateManager gsm, String gamePin) {
        super(gsm);
        this.view = new GuessCharacterView(gamePin);
        this.helpController = new HelpButtonController(gsm);
        this.homeController = new HomeButtonController(gsm);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed();
        });


        // Handles the "Home" button press and switches to the LoginState.
        view.getHomeButtonView().setClickListener(() -> {
            homeController.onHomePressed();
        });

        view.getButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (view.getSelectedCharacter() == null) {
                    System.out.println("No character was selected.");
                } else {
                    System.out.println(view.getSelectedCharacter().getName());
                }
            }
        });
    }

    @Override
    protected void handleInput() {
        //handle input here
    }

    @Override
    public void update(float dt) {
        handleInput();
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
