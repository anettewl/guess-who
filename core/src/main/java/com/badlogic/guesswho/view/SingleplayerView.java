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
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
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
    private final Texture title;
    private final Texture placeholderBg;

    private final Texture sendUpTexture;
    private final Texture sendDownTexture;
    private final TextButton sendButton;

    private final Texture guessUpTexture;
    private final Texture guessDownTexture;
    private final TextButton guessButton;

    private final CharacterManager characterManager;
    private final ShapeRenderer shapeRenderer;

    private final Stage stage;
    private final SpriteBatch sb;

    private final HelpButtonView helpButtonView;
    private final QuitButtonView quitButtonView;

    private final BitmapFont font;
    private final BitmapFont fontSelected;

    private final Table scrollContainer;
    private Texture scrollPaneTexture;



    private Label selectedLabel = null;
    private final PopUpView popupView;

    public SingleplayerView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        grid = new Texture("GameFeatures/GridView.png");
        title = new Texture("SubTitles/ChooseQuestion.png");
        placeholderBg = new Texture("GameFeatures/PlaceholderQuestion.png");
        popupView = new PopUpView();
        popupView.addToStage(stage);

        characterManager = new CharacterManager(false, null);
        shapeRenderer = new ShapeRenderer();

        helpButtonView = new HelpButtonView();
        quitButtonView = new QuitButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 50);
        fontSelected = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 50);

        scrollContainer = createScrollableQuestionArea();
        stage.addActor(scrollContainer);

        // Send button setup
        sendUpTexture   = new Texture(Gdx.files.internal("Buttons/Send.png"));
        sendDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/Send.png"));
        Drawable sendUpDrawable   = new TextureRegionDrawable(new TextureRegion(sendUpTexture));
        Drawable sendDownDrawable = new TextureRegionDrawable(new TextureRegion(sendDownTexture));

        TextButton.TextButtonStyle sendStyle = new TextButton.TextButtonStyle();
        sendStyle.font = font;
        sendStyle.up   = sendUpDrawable;
        sendStyle.down = sendDownDrawable;

        float sendButtonWidth = GuessWho.WIDTH * 0.35f;
        float sendButtonHeight = sendButtonWidth * (39f / 102f);
        float sendButtonX = (GuessWho.WIDTH - sendButtonWidth) * 0.95f;
        float sendButtonY = GuessWho.HEIGHT * 0.015f;

        sendButton = new TextButton("", sendStyle);
        sendButton.setSize(sendButtonWidth, sendButtonHeight);
        sendButton.setPosition(sendButtonX, sendButtonY);

        // Guess button setup
        guessUpTexture   = new Texture(Gdx.files.internal("Buttons/guess.png"));
        guessDownTexture = new Texture(Gdx.files.internal("ButtonsClicked/guess.png"));
        Drawable guessUpDrawable   = new TextureRegionDrawable(new TextureRegion(guessUpTexture));
        Drawable guessDownDrawable = new TextureRegionDrawable(new TextureRegion(guessDownTexture));


        TextButton.TextButtonStyle guessStyle = new TextButton.TextButtonStyle();
        guessStyle.font = font;
        guessStyle.up   = guessUpDrawable;
        guessStyle.down = guessDownDrawable;

        float guessButtonWidth = GuessWho.WIDTH * 0.35f;
        float guessButtonHeight = guessButtonWidth * (39f / 102f);
        float guessButtonX = (GuessWho.WIDTH - guessButtonWidth) * 0.05f;
        float guessButtonY = GuessWho.HEIGHT * 0.015f;

        guessButton = new TextButton("", guessStyle);
        guessButton.setSize(guessButtonWidth, guessButtonHeight);
        guessButton.setPosition(guessButtonX, guessButtonY);


        stage.addActor(sendButton);
        stage.addActor(guessButton);
    }

    private Table createScrollableQuestionArea() {
        Table content = new Table();
        content.top().left().pad(20);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setFadeScrollBars(false);

        scrollPaneTexture = new Texture(Gdx.files.internal("GameFeatures/ScrollBar.png"));
        TextureRegionDrawable scrollPaneBackground = new TextureRegionDrawable(new TextureRegion(scrollPaneTexture));
        TextureRegionDrawable background = new TextureRegionDrawable(new TextureRegion(placeholderBg));
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        scrollStyle.background = background;
        scrollStyle.vScrollKnob = scrollPaneBackground;
        scrollPane.setStyle(scrollStyle);
        scrollPane.setFadeScrollBars(false);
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
            Label.LabelStyle selectedStyle = new Label.LabelStyle(fontSelected, com.badlogic.gdx.graphics.Color.valueOf("DD1C4C"));

            Label label = new Label(question.getQuestion(), normalStyle);
            label.setWrap(true);
            label.setAlignment(Align.left);

            label.addListener(new com.badlogic.gdx.scenes.scene2d.InputListener() {
                @Override
                public boolean touchDown(com.badlogic.gdx.scenes.scene2d.InputEvent event, float x, float y, int pointer, int button) {
                    if (selectedLabel != null) {
                        selectedLabel.setStyle(normalStyle);
                    }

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
        quitButtonView.render(sb);


        float gridWidth = GuessWho.WIDTH * 0.90f;
        float gridHeight = GuessWho.HEIGHT * 0.45f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.46f;
        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        float titleWidth = GuessWho.WIDTH * 0.75f;
        float titleHeight = titleWidth * 0.08f;
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = gridY - titleHeight - 50f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
        sb.end();


        characterManager.render(sb, shapeRenderer);


        if (Gdx.input.justTouched()) {
            float inputX = Gdx.input.getX();
            float inputY = Gdx.graphics.getHeight() - Gdx.input.getY(); // flip Y-axis

            for (CharacterCard card : characterManager.getCharacterCards()) {
                float cardX = card.getX();
                float cardY = card.getY();
                float width = 176;
                float height = 180;

                if (inputX >= cardX && inputX <= cardX + width &&
                    inputY >= cardY && inputY <= cardY + height) {
                    card.toggleCrossedOut();
                    break;
                }
            }
        }
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }


    public void dispose() {
        grid.dispose();
        sendUpTexture.dispose();
        sendDownTexture.dispose();
        guessUpTexture.dispose();
        guessDownTexture.dispose();
        title.dispose();
        placeholderBg.dispose();
        font.dispose();
        characterManager.dispose();
        shapeRenderer.dispose();
        stage.dispose();
        scrollPaneTexture.dispose();

    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public com.badlogic.guesswho.view.QuitButtonView getQuitButtonView() {
        return quitButtonView;
    }

    public Stage getStage() {
        return stage;
    }

    public TextButton getSendButton() {
        return sendButton;
    }

    public TextButton getGuessButton() {
        return guessButton;
    }

    public String getSelectedQuestion() {
        return selectedLabel != null ? selectedLabel.getText().toString() : null;
    }
    public PopUpView getPopupView() {
        return popupView;
    }
}
