package com.badlogic.guesswho.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.FontUtils;

public class LeaderboardView {

    private final Texture helpCircle;

    private final Texture homeButton;

    private final Texture title;

    private final Texture subTitle;

    private final Texture podium;

    private final BitmapFont font;

    private String firstPlace = "1st Place";
    private String secondPlace = "2nd Place";
    private String thirdPlace = "3rd Place";

    private final BitmapFont heading;
    private String tableHeading = "Top game masters";

    private final Texture tableBackground;

    public LeaderboardView() {
        helpCircle = new Texture("Buttons/HelpCircle.png");
        homeButton = new Texture("Buttons/HomeButton.png");
        title = new Texture("Titles/LeaderboardTitle.png");
        subTitle = new Texture("SubTitles/WhoHasWonTheMostGames.png");
        podium = new Texture("GameFeatures/Leaderboard.png");
        tableBackground = new Texture("GameFeatures/TableBackground.png");

        //font = new BitmapFont();
        font = FontUtils.createFont("fonts/Quicksand-Medium.ttf", 15, Color.BLACK);
        font.getData().setScale(2.3f);
        font.setColor(0f, 0f, 0f, 1f);

        heading = FontUtils.createFont("fonts/Quicksand-Medium.ttf", 50, Color.BLACK);
    }

    public void render(SpriteBatch sb, Viewport viewport) {
        sb.setProjectionMatrix(viewport.getCamera().combined);
        sb.begin();

        float buttonWidth = GuessWho.WIDTH * 0.1f;
        float buttonHeight = buttonWidth;
        float buttonX = GuessWho.WIDTH - 1050;
        float buttonY = GuessWho.HEIGHT - buttonHeight - 20;

        sb.draw(helpCircle, buttonX, buttonY, buttonWidth, buttonHeight);

        sb.draw(homeButton, buttonX + 130, buttonY, buttonWidth * 0.8f, buttonHeight);

        float titleWidth = GuessWho.WIDTH * 0.70f;
        float titleHeight = titleWidth * (10f / 100f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = (GuessWho.HEIGHT - (titleHeight*2) - 200f);

        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        float subTitleWidth = GuessWho.WIDTH * 0.50f;
        float subTitleHeight = titleWidth * (15f / 100f);
        float subTitleX = (GuessWho.WIDTH - subTitleWidth) / 2f;
        float subTitleY = (GuessWho.HEIGHT - (subTitleHeight*2) - 300f);

        sb.draw(subTitle, subTitleX, subTitleY, subTitleWidth, subTitleHeight);

        float podiumWidth = GuessWho.WIDTH * 0.60f;
        float podiumHeight = titleWidth * (10f / 17f);
        float podiumX = (GuessWho.WIDTH - podiumWidth) / 2f;
        float podiumY = (GuessWho.HEIGHT - (podiumHeight*2) - 230f);

        sb.draw(podium, podiumX, podiumY, podiumWidth, podiumHeight);

        float firstX = (podiumX + podiumWidth)/2f + 40;
        float firstY = podiumY + podiumHeight * 1.1f;

        float secondX = podiumX + podiumWidth * 0.055f;
        float secondY = podiumY + podiumHeight * 0.73f;

        float thirdX = podiumX + podiumWidth * 0.73f;
        float thirdY = podiumY + podiumHeight * 0.52f;

        font.draw(sb, firstPlace, firstX, firstY);
        font.draw(sb, secondPlace, secondX, secondY);
        font.draw(sb, thirdPlace, thirdX, thirdY);

        float headingX = GuessWho.WIDTH * 0.07f;
        float headingY = GuessWho.HEIGHT * 0.48f;

        heading.draw(sb, tableHeading, headingX, headingY);

        float tableWidth = GuessWho.WIDTH * 0.90f;
        float tableHeight = GuessWho.HEIGHT * 0.40f;
        float tableX = (GuessWho.WIDTH - tableWidth) / 2f;
        float tableY = (GuessWho.HEIGHT - (tableHeight * 2) - 350f);

        sb.draw(tableBackground, tableX, tableY, tableWidth, tableHeight);

        sb.end();
    }

    public void dispose(){
        helpCircle.dispose();
        homeButton.dispose();
        title.dispose();
        subTitle.dispose();
        podium.dispose();
        font.dispose();
        tableBackground.dispose();
    }
}



