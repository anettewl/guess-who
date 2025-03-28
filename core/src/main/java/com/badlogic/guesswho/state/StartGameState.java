package com.badlogic.guesswho.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.view.StartGameView;


public class StartGameState extends State {

    private final Viewport viewport;
    private final StartGameView view;


    public StartGameState(GameStateManager gsm) {
        super(gsm);

        // Set up camera and viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();


        // Create our View (which sets up the stage, buttons, textures, etc.)
        view = new StartGameView(viewport);

        // Let the stage handle input events
        Gdx.input.setInputProcessor(view.getStage());

        // Add button listeners to handle user actions:
        view.getCreateButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                // Handle "Create" button logic here.
                // Example: gsm.set(new CreateGameState(gsm));
                System.out.println("Create");
            }
        });

        view.getJoinButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                // Handle "Join" button logic here.
                // Example: gsm.set(new JoinGameState(gsm));
                System.out.println("Join");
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
        view.render(sb, viewport);
    }

    @Override
    public void dispose() {
        // Dispose resources in the view
        view.dispose();
    }
}
