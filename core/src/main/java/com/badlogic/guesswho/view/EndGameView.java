package com.badlogic.guesswho.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class EndGameView {
    private final Texture backToMenu;
    private final Texture newGame;
    private final Texture subTitle;
    private final Texture title;
    private final boolean isWinner;

    public EndGameView(boolean isWinner) {
        this.isWinner = isWinner;

        backToMenu = new Texture("Buttons/BackToMenu.png");
        newGame = new Texture("Buttons/NewGame.png");
        subTitle = new Texture("SubTitles/Subtitle.png");

        if (isWinner) {
            title = new Texture("Titles/WinningTitle.png");
        } else {
            title = new Texture("Titles/LosingTitle.png");
        }
    }

    public void render(SpriteBatch sb, Viewport viewport) {
        sb.setProjectionMatrix(viewport.getCamera().combined);
        sb.begin();

        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 290f);

        float backToMenuY = GuessWho.HEIGHT * 0.10f;
        float newGameY = GuessWho.HEIGHT * 0.22f;
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;

        sb.draw(backToMenu, buttonX, backToMenuY, buttonWidth, buttonHeight);
        sb.draw(newGame, buttonX, newGameY, buttonWidth, buttonHeight);

        float titleWidth = GuessWho.WIDTH * 0.8f;
        float titleHeight = titleWidth * (200f / 750f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.8f;

        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        float subTitleWidth = GuessWho.WIDTH * 0.5f;
        float subTitleHeight = subTitleWidth * (50f / 700f);
        float subTitleX = (GuessWho.WIDTH - subTitleWidth) / 2f;
        float subTitleY = GuessWho.HEIGHT * 0.75f;

        sb.draw(subTitle, subTitleX, subTitleY, subTitleWidth, subTitleHeight);

        sb.end();
    }

    public void dispose() {
        backToMenu.dispose();
        newGame.dispose();
        subTitle.dispose();
        title.dispose();
    }
}
