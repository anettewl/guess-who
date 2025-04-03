package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.LeaderboardManager;
import com.badlogic.guesswho.model.UserModel;
import com.badlogic.guesswho.utils.FontUtils;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

import java.util.ArrayList;
import java.util.List;

public class LeaderboardView {

    private HelpButtonView helpButtonView;

    private final Texture title;

    private final Stage stage;

    private final Texture subTitle;

    private final Texture podium;

    private final BitmapFont font;
    private final BitmapFont fontPodium;

    private String firstPlace = "1st Place";
    private String secondPlace = "2nd Place";
    private String thirdPlace = "3rd Place";

    private final BitmapFont heading;
    private String tableHeading = "Top game masters";

    private final Texture tableBackground;
    private HomeButtonView homeButtonView;
    private final SpriteBatch sb;

    private List<UserModel> topPlayers = new ArrayList<>();

    private String currentUserScoreDisplay = "";

    public LeaderboardView() {
        title = new Texture("Titles/LeaderboardTitle.png");
        subTitle = new Texture("SubTitles/WhoHasWonTheMostGames.png");
        podium = new Texture("GameFeatures/Leaderboard.png");
        tableBackground = new Texture("GameFeatures/TableBackground.png");
        homeButtonView = new HomeButtonView();
        helpButtonView = new HelpButtonView();

        //font = new BitmapFont();
        font = FontUtils.createFont("fonts/Quicksand-Medium.ttf", 48, Color.BLACK);
        fontPodium = FontUtils.createFont("fonts/Quicksand-Medium.ttf", 42, Color.BLACK);
        font.setColor(0f, 0f, 0f, 1f);

        heading = FontUtils.createFont("fonts/Quicksand-Medium.ttf", 50, Color.BLACK);

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

    }

    /**
     * Sets the top three users in the leaderboard.
     * @param top3 The top three users.
     */
    public void setTopThreeUsers(List<UserModel> top3) {
        firstPlace = top3.size() > 0 ? top3.get(0).getUsername() : "";
        secondPlace = top3.size() > 1 ? top3.get(1).getUsername() : "";
        thirdPlace = top3.size() > 2 ? top3.get(2).getUsername() : "";
    }


    /**
     * Sets the current user's score in the leaderboard.
     * @param username The username of the current user.
     * @param score The score of the current user.
     */
    public void setCurrentUserScore(String username, int score) {
        this.currentUserScoreDisplay = "Your score: "  + score;
    }


    public void setTopUsers(List<UserModel> users) {
        this.topPlayers = users;
    }

    public void render() {
        sb.begin();


        helpButtonView.render(sb);
        homeButtonView.render(sb);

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

        float firstX = (podiumX + podiumWidth)/2f + 65;
        float firstY = podiumY + podiumHeight * 1.1f;

        float secondX = podiumX + podiumWidth * 0.055f;
        float secondY = podiumY + podiumHeight * 0.73f;

        float thirdX = podiumX + podiumWidth * 0.73f;
        float thirdY = podiumY + podiumHeight * 0.52f;

        fontPodium.draw(sb, firstPlace, firstX, firstY);
        fontPodium.draw(sb, secondPlace, secondX, secondY);
        fontPodium.draw(sb, thirdPlace, thirdX, thirdY);

        GlyphLayout layout = new GlyphLayout();
        layout.setText(font, currentUserScoreDisplay);

        float textX = (GuessWho.WIDTH - layout.width) / 2f;
        float textY = podiumY - 40f;
        font.draw(sb, layout, textX, textY);


        float headingX = GuessWho.WIDTH * 0.07f;
        float headingY = GuessWho.HEIGHT * 0.42f;

        heading.draw(sb, tableHeading, headingX, headingY);

        float tableWidth = GuessWho.WIDTH * 0.90f;
        float tableHeight = GuessWho.HEIGHT * 0.33f;
        float tableX = (GuessWho.WIDTH - tableWidth) / 2f;
        float tableY = (GuessWho.HEIGHT - (GuessWho.HEIGHT * 0.40f * 2) - 350f);

        sb.draw(tableBackground, tableX, tableY, tableWidth, tableHeight);

        float entryStartY = tableY + tableHeight - 60f;
        float lineSpacing = 70f;
        float entryStartX = tableX + 40f;

        for (int i = 0; i < topPlayers.size(); i++) {
            UserModel user = topPlayers.get(i);

            String rank = (i + 1) + ".";
            String name = user.getUsername();
            String score = String.valueOf(user.getScore());

            float rowY = entryStartY - i * lineSpacing;

            font.draw(sb, rank, entryStartX, entryStartY - i * lineSpacing);
            font.draw(sb, name, entryStartX + 100f, rowY);
            font.draw(sb, score, tableX + tableWidth - 120f, rowY);
        }

        sb.end();
    }

    public void dispose(){
        title.dispose();
        subTitle.dispose();
        podium.dispose();
        font.dispose();
        fontPodium.dispose();
        tableBackground.dispose();
    }

    public HomeButtonView getHomeButtonView() {
        return homeButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public Stage getStage() {
        return stage;
    }
}



