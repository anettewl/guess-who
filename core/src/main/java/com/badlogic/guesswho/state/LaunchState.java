package com.badlogic.guesswho.state;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class LaunchState extends State {

    private final Texture logo;
    private final Texture singlePB;
    private final Texture multiPB;
    private final Viewport viewport;

    public LaunchState(GameStateManager gsm) {
        super(gsm);

        // Set up camera and viewport
        camera.setToOrtho(false, GuessWho.WIDTH, GuessWho.HEIGHT);
        viewport = new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT, camera);
        viewport.apply();
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();

        logo = new Texture("logo.png");
        multiPB = new Texture("multiPB.png");
        singlePB = new Texture("singlePB.png");
    }

    @Override
    public void handleInput() {
//        if (Gdx.input.) {
//
//        }
    }

    @Override
    public void update(float dt) {
        handleInput();
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setProjectionMatrix(camera.combined);
        sb.begin();

        // Dynamic scaling based on viewport size
        float logoSize = GuessWho.WIDTH * 0.75f;
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f); // Maintain aspect ratio

        // Center elements dynamically
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.5f;

        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float multiY = GuessWho.HEIGHT * 0.35f;
        float singleY = GuessWho.HEIGHT * 0.23f;

        // Draw UI elements
        sb.draw(logo, logoX, logoY, logoSize, logoSize);
        sb.draw(multiPB, buttonX, multiY, buttonWidth, buttonHeight);
        sb.draw(singlePB, buttonX, singleY, buttonWidth, buttonHeight);

        sb.end();
    }

    // may not be needed
    public void resize(int width, int height) {
        viewport.update(width, height);
        camera.position.set(GuessWho.WIDTH / 2f, GuessWho.HEIGHT / 2f, 0);
        camera.update();
    }

    @Override
    public void dispose() {
        logo.dispose();
        multiPB.dispose();
        singlePB.dispose();
    }
}
