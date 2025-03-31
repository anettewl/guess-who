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

public class StartGameView {

    private final Stage stage;
    private final Texture logo;
    private final Texture title;
    private final Texture createUpTexture;
    private final Texture createDownTexture;
    private final Texture joinUpTexture;
    private final Texture joinDownTexture;

    private final BitmapFont font;
    private final TextButton createButton;
    private final TextButton joinButton;
    private LeaderboardButtonView leaderboardButtonView;

    private HelpButtonView helpButtonView;

    private final SpriteBatch sb;

    public StartGameView() {

        this.leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        this.helpButtonView = new HelpButtonView();

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        // Load resources
        logo = new Texture("Logo/logo.png");
        title = new Texture("SubTitles/AlreadyCreatedAGamePin.png");

        // Create a font (used by the buttons)
        font = new BitmapFont();
        font.getData().setScale(2f);

        // Dynamic scaling based on viewport size
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f); // Maintain aspect ratio
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float createY = GuessWho.HEIGHT * 0.38f;
        float joinY   = GuessWho.HEIGHT * 0.28f;

        // Create button textures
        createUpTexture   = new Texture(Gdx.files.internal("Buttons/CreateGame.png"));
        createDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/CreateGame.png"));
        joinUpTexture     = new Texture(Gdx.files.internal("Buttons/JoinAGame.png"));
        joinDownTexture   = new Texture(Gdx.files.internal("ButtonsClicked/JoinGame.png"));

        // Create button styles
        TextButton.TextButtonStyle createStyle = new TextButton.TextButtonStyle();
        createStyle.font = font;
        createStyle.up   = new TextureRegionDrawable(new TextureRegion(createUpTexture));
        createStyle.down = new TextureRegionDrawable(new TextureRegion(createDownTexture));

        TextButton.TextButtonStyle joinStyle = new TextButton.TextButtonStyle();
        joinStyle.font = font;
        joinStyle.up   = new TextureRegionDrawable(new TextureRegion(joinUpTexture));
        joinStyle.down = new TextureRegionDrawable(new TextureRegion(joinDownTexture));

        // Create the buttons
        createButton = new TextButton("", createStyle);
        createButton.setSize(buttonWidth, buttonHeight);
        createButton.setPosition(buttonX, createY);

        joinButton = new TextButton("", joinStyle);
        joinButton.setSize(buttonWidth, buttonHeight);
        joinButton.setPosition(buttonX, joinY);

        // Add buttons to stage
        stage.addActor(createButton);
        stage.addActor(joinButton);
    }

    /**
     * This is your “draw” or “render” function for just the visual portion.
     */
    public void render() {
        sb.begin();

        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);

        // Draw the logo
        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);

        // Draw the title
        float titleWidth  = GuessWho.WIDTH * 0.80f;
        float titleHeight = titleWidth * (287f / 1372f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.48f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        sb.end();

        // Draw the Stage (buttons)
        stage.draw();
    }

    /**
     * Let the stage process input and run UI logic.
     */
    public void update(float dt) {
        stage.act(dt);
    }

    /**
     * Dispose of assets used in this view.
     */
    public void dispose() {
        logo.dispose();
        title.dispose();
        createUpTexture.dispose();
        createDownTexture.dispose();
        joinUpTexture.dispose();
        joinDownTexture.dispose();
        font.dispose();
        stage.dispose();
    }

    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public Stage getStage() {
        return stage;
    }

    public TextButton getCreateButton() {
        return createButton;
    }

    public TextButton getJoinButton() {
        return joinButton;
    }

}
