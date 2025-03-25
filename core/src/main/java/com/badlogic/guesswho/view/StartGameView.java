package com.badlogic.guesswho.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class StartGameView {

    private final Texture createGame;
    private final Texture joinGame;
    private final Texture subTitle;
    private final Texture logo;



    public StartGameView() {
        createGame = new Texture("Buttons/CreateGame.png");
        joinGame = new Texture("Buttons/JoinAGame.png");
        subTitle = new Texture("SubTitles/AlreadyCreatedAGamePin.png");
        logo = new Texture("Logo/logo.png");

    }

    public void render(SpriteBatch sb, Viewport viewport) {
        sb.setProjectionMatrix(viewport.getCamera().combined);
        sb.begin();

        float logoWidth = GuessWho.WIDTH * 0.8f;
        float logoHeight = logo.getHeight()  * ( logoWidth/ (float) logo.getWidth());
        float logoX = (GuessWho.WIDTH - logoWidth) / 2f;
        float logoY = GuessWho.HEIGHT * 0.35f;

        sb.draw(logo, logoX, logoY, logoWidth, logoHeight);

        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 290f);

        float createGameY = GuessWho.HEIGHT* 0.10f;
        float joinGameY = GuessWho.HEIGHT * 0.22f;
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;

        sb.draw(createGame, buttonX, joinGameY, buttonWidth, buttonHeight);
        sb.draw(joinGame, buttonX, createGameY, buttonWidth, buttonHeight);


        float subTitleWidth = GuessWho.WIDTH * 0.8f;
        float subTitleHeight = GuessWho.HEIGHT * 0.1f;
        float subTitleX = (GuessWho.WIDTH - subTitleWidth) / 2f;
        float subTitleY = GuessWho.HEIGHT * 0.75f;


        sb.draw(subTitle, subTitleX, subTitleY, subTitleWidth, subTitleHeight);

        sb.end();
    }

    public void dispose() {
        createGame.dispose();
        joinGame.dispose();
        subTitle.dispose();
        logo.dispose();
    }
}

