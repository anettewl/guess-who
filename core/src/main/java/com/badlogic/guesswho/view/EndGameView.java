package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.guesswho.GuessWho;

public class EndGameView {
    private final Texture subTitle;
    private final Texture title;
    private final BitmapFont font;

    private final Stage stage;
    private final SpriteBatch sb;
    private final boolean isWinner;

    private LeaderboardButtonView leaderboardButtonView;

    private HelpButtonView helpButtonView;

    private final Texture newGameUpTexture;
    private final Texture newGameDownTexture;
    private final TextButton newGameButton;

    private final Texture leaderboardUpTexture;
    private final Texture leaderboardDownTexture;
    private final TextButton leaderboardButton;



    public EndGameView(boolean isWinner) {
        this.leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        this.helpButtonView = new HelpButtonView();

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        this.isWinner = isWinner;

        // Create the font
        font = new BitmapFont();
        font.getData().setScale(2f);


        // Calculate dynamic button sizing
        float buttonWidth  = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f); // maintain aspect ratio
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float newGameY  = GuessWho.HEIGHT * 0.38f;
        float leaderboardY = GuessWho.HEIGHT * 0.28f;


        if (isWinner) {
            title = new Texture("Titles/WinningTitle.png");
            subTitle = new Texture("SubTitles/WinningSubTitle.png");
        } else {
            title = new Texture("Titles/LosingTitle.png");
            subTitle = new Texture("SubTitles/LosingSubTitle.png");
        }

        // newGame button
        newGameUpTexture   = new Texture(Gdx.files.internal("Buttons/NewGame.png"));
        newGameDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/NewGameClicked.png"));
        Drawable newGameUpDrawable   = new TextureRegionDrawable(new TextureRegion(newGameUpTexture));
        Drawable newGameDownDrawable = new TextureRegionDrawable(new TextureRegion(newGameDownTexture));

        TextButton.TextButtonStyle newGameStyle = new TextButton.TextButtonStyle();
        newGameStyle.font = font;
        newGameStyle.up   = newGameUpDrawable;
        newGameStyle.down = newGameDownDrawable;

        newGameButton = new TextButton("", newGameStyle);
        newGameButton.setSize(buttonWidth, buttonHeight);
        newGameButton.setPosition(buttonX, newGameY);

        // leaderboard button
        leaderboardUpTexture  = new Texture(Gdx.files.internal("Buttons/GoToLeaderboard.png"));
        leaderboardDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/GoToLeaderboardClicked.png"));
        Drawable leaderboardUpDrawable   = new TextureRegionDrawable(new TextureRegion(leaderboardUpTexture));
        Drawable leaderboardDownDrawable = new TextureRegionDrawable(new TextureRegion(leaderboardDownTexture));

        TextButton.TextButtonStyle leaderboardStyle = new TextButton.TextButtonStyle();
        leaderboardStyle.font = font;
        leaderboardStyle.up   = leaderboardUpDrawable;
        leaderboardStyle.down = leaderboardDownDrawable;

        leaderboardButton = new TextButton("", leaderboardStyle);
        leaderboardButton.setSize(buttonWidth, buttonHeight);
        leaderboardButton.setPosition(buttonX, leaderboardY);

        // Add buttons to the Stage
        stage.addActor(newGameButton);
        stage.addActor(leaderboardButton);


    }

    public void render() {
        sb.begin();

        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);

        //float buttonWidth = GuessWho.WIDTH * 0.85f;
        //float buttonHeight = buttonWidth * (55f / 290f);

        //float backToMenuY = GuessWho.HEIGHT * 0.10f;
        //float newGameY = GuessWho.HEIGHT * 0.22f;
        //float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;

        //sb.draw(goToLeaderboard, buttonX, backToMenuY, buttonWidth, buttonHeight);
        //sb.draw(newGame, buttonX, newGameY, buttonWidth, buttonHeight);

        float titleWidth = GuessWho.WIDTH * 0.8f;
        float titleHeight = titleWidth * (200f / 750f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.8f;

        sb.draw(title, titleX, titleY, titleWidth, titleHeight);


        float subTitleHeight;
        if (isWinner) {
            subTitleHeight = GuessWho.HEIGHT * 0.045f;
        } else {
            subTitleHeight = GuessWho.HEIGHT * 0.03f;
        }

// Beregn bredde basert på riktig aspektforhold
        float subTitleWidth;
        if (isWinner) {
            subTitleWidth = subTitleHeight * (933f / 157f);  // WinningSubTitle aspektforhold
        } else {
            subTitleWidth = subTitleHeight * (1192f / 96f);  // LosingSubTitle aspektforhold
        }

        float subTitleY = titleY - titleHeight - 20f;
        float subTitleX = (GuessWho.WIDTH - subTitleWidth) / 2f;
        sb.draw(subTitle, subTitleX, subTitleY, subTitleWidth, subTitleHeight);

        sb.end();

        stage.draw();

    }

    /**
     * Let the stage process its actors.
     */
    public void update(float dt) {
        stage.act(dt);
    }

    public void dispose() {
        subTitle.dispose();
        title.dispose();
        font.dispose();
        newGameUpTexture.dispose();
        newGameDownTexture.dispose();
        leaderboardUpTexture.dispose();
        leaderboardDownTexture.dispose();
        stage.dispose();

    }

    // Getters for the stage & buttons:
    public Stage getStage() {
        return stage;
    }

    public TextButton getNewGameButton() {
        return newGameButton;
    }

    public TextButton getLeaderboardButton() {
        return leaderboardButton;
    }


    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }


}
