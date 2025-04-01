package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.controller.HelpButtonController;
import com.badlogic.guesswho.controller.HomeButtonController;

import com.badlogic.guesswho.view.ChooseCharacterView;


public class ChooseCharacterState extends State {

    private final ChooseCharacterView view;
    private final HomeButtonController homeController;
    private final HelpButtonController helpController;

    public ChooseCharacterState(GameStateManager gsm, String gamePin) {
        super(gsm);
        this.view = new ChooseCharacterView();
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

        view.getChooseButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                System.out.println("Choose clicked");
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
