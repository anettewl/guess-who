package com.badlogic.guesswho.view;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;

public class PauseStateView {

    private final Texture blurredBackground;
    private final Texture playIcon; //spillsymbol
    private final Texture xIcon; //xsymbol om man vil quitte spillet

    private final Texture resumeGameSubtitle;
    private final Texture quitGameSubtitle;

    private final boolean isPaused;


    public PauseStateView(boolean isPaused) {
        this.isPaused = isPaused;

        blurredBackground = new Texture("GameFeatures/BlurredScreen.png");
        playIcon = new Texture("Buttons/PlayCircle.png");
        xIcon = new Texture("Buttons/QuitGame.png");
        resumeGameSubtitle = new Texture("SubTitles/ResumeGame_.png");
        quitGameSubtitle = new Texture("SubTitles/QuitGame.png");
    }


    public void render(SpriteBatch sb) {
        sb.begin();

        sb.draw(
            blurredBackground,
            0, 0,
            GuessWho.WIDTH,
            GuessWho.HEIGHT
        );

        // buttons
        float buttonWidth = GuessWho.WIDTH * 0.8f;
        float buttonX = (GuessWho.WIDTH - buttonWidth) /2f;

        // position in height
        float playY = GuessWho.HEIGHT * 0.55f;
        float quitY = GuessWho.HEIGHT * 0.15f;

        sb.draw(playIcon, buttonX, playY, buttonWidth, buttonWidth);
        sb.draw(xIcon, buttonX, quitY, buttonWidth, buttonWidth);

        // subtitles
        float textWidth = GuessWho.WIDTH * 0.4f;
        float textHeight = textWidth * (100f / 600f);
        float textX = (GuessWho.WIDTH - textWidth) / 2f;
        float resumeTextY = playY - GuessWho.HEIGHT * 0.03f; // subtitle under playbutton
        float quitTextY = quitY - GuessWho.HEIGHT * 0.03f;   // subtitle under quitbutton

        sb.draw(resumeGameSubtitle, textX, resumeTextY, textWidth, textHeight);
        sb.draw(quitGameSubtitle, textX, quitTextY, textWidth, textHeight);

        sb.end();
    }

    public void dispose() {
        playIcon.dispose();
        xIcon.dispose();
        blurredBackground.dispose();
        resumeGameSubtitle.dispose();
        quitGameSubtitle.dispose();
    }
}
