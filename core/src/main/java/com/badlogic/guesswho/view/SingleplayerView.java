package com.badlogic.guesswho.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.CharacterManager;
import com.badlogic.guesswho.model.QuestionsModel;
import com.badlogic.guesswho.utils.FontUtils;

import java.util.List;

public class SingleplayerView {

    private final Texture grid;
    private final Texture sendButton;
    private final Texture title;
    private final Texture placeholderBg;

    private final CharacterManager characterManager;
    private final ShapeRenderer shapeRenderer;

    private final Stage stage;
    private final SpriteBatch sb;

    private final HelpButtonView helpButtonView;
    private final PauseButtonView pauseButtonView;

    private final BitmapFont font;
    private final BitmapFont fontSelected;

    private final Table scrollContainer;

    private Label selectedLabel = null;

    public SingleplayerView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        grid = new Texture("GameFeatures/GridView.png");
        title = new Texture("SubTitles/WhatIsYourQuestion_.png");
        sendButton = new Texture("Buttons/Send.png");
        placeholderBg = new Texture("GameFeatures/PlaceholderQuestion.png");

        characterManager = new CharacterManager(false);
        shapeRenderer = new ShapeRenderer();

        helpButtonView = new HelpButtonView();
        pauseButtonView = new PauseButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 50);
        fontSelected = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 50);

        scrollContainer = createScrollableQuestionArea();
        stage.addActor(scrollContainer);
    }

    private Table createScrollableQuestionArea() {
        Table content = new Table();
        content.top().left().pad(20);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setFadeScrollBars(false);

        // Add background from placeholderQuestion.png
        TextureRegionDrawable background = new TextureRegionDrawable(new TextureRegion(placeholderBg));
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        scrollStyle.background = background;
        scrollPane.setStyle(scrollStyle);

        Table container = new Table();

        float width = GuessWho.WIDTH * 0.85f;
        float height = width * (275f / 343f);
        float gridY = GuessWho.HEIGHT * 0.46f;

        float titleWidth = GuessWho.WIDTH * 0.55f;
        float titleHeight = titleWidth * 0.10f;
        float titleY = gridY - titleHeight - 60f;

        float x = (GuessWho.WIDTH - width) / 2f;
        float y = titleY - height - 20f;

        container.setBounds(x, y, width, height);
        container.add(scrollPane).expand().fill();

        return container;
    }

    public void setQuestions(List<QuestionsModel> questions) {
        Table contentTable = (Table) ((ScrollPane) scrollContainer.getChildren().first()).getWidget();
        contentTable.clearChildren();

        for (QuestionsModel question : questions) {
            Label.LabelStyle normalStyle = new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.BLACK);
            Label.LabelStyle selectedStyle = new Label.LabelStyle(fontSelected, com.badlogic.gdx.graphics.Color.valueOf("DD1C4C")); // blue

            Label label = new Label(question.getQuestion(), normalStyle);
            label.setWrap(true);
            label.setAlignment(Align.left);

            // Add click listener for selection
            label.addListener(new com.badlogic.gdx.scenes.scene2d.InputListener() {
                @Override
                public boolean touchDown(com.badlogic.gdx.scenes.scene2d.InputEvent event, float x, float y, int pointer, int button) {
                    // Deselect old
                    if (selectedLabel != null) {
                        selectedLabel.setStyle(normalStyle);
                    }

                    // Select new
                    selectedLabel = label;
                    selectedLabel.setStyle(selectedStyle);

                    return true;
                }
            });

            contentTable.add(label)
                .width(GuessWho.WIDTH * 0.8f)
                .padTop(10)
                .padBottom(35)
                .left()
                .row();
        }
    }


    public void render() {
        sb.begin();
        helpButtonView.render(sb);
        pauseButtonView.render(sb);

        float gridWidth = GuessWho.WIDTH * 0.90f;
        float gridHeight = GuessWho.HEIGHT * 0.45f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.46f;
        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        float titleWidth = GuessWho.WIDTH * 0.55f;
        float titleHeight = titleWidth * 0.10f;
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = gridY - titleHeight - 60f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        float buttonWidth = GuessWho.WIDTH * 0.35f;
        float buttonHeight = buttonWidth * (39f / 102f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) *0.95f;
        float sendButtonY = GuessWho.HEIGHT * 0.015f;
        sb.draw(sendButton, buttonX, sendButtonY, buttonWidth, buttonHeight);
        sb.end();

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();

        characterManager.render(sb, shapeRenderer);
    }

    public void dispose() {
        grid.dispose();
        sendButton.dispose();
        title.dispose();
        placeholderBg.dispose();
        font.dispose();
        characterManager.dispose();
        shapeRenderer.dispose();
        stage.dispose();
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public PauseButtonView getPauseButtonView() {
        return pauseButtonView;
    }

    public Stage getStage() {
        return stage;
    }
}
