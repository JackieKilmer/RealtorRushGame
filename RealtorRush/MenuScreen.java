public class MenuScreen extends BaseScreen {
    @Override
    public void create() {
        Label titleLabel = new Label("Realtor Rush", BaseGame.labelStyle);
        titleLabel.setFontScale(2);
        titleLabel.setAlignment(Align.center);

        TextButton startButton = new TextButton("Start Game", BaseGame.textButtonStyle);
        startButton.addListener(new ChangeListener() {
            public void changed(ChangeEvent ce, Actor a) {
                BaseGame.setActiveScreen(new LevelScreen());
            }
        });

        TextButton instructionsButton = new TextButton("Instructions", BaseGame.textButtonStyle);
        instructionsButton.addListener(new ChangeListener() {
            public void changed(ChangeEvent ce, Actor a) {
                BaseGame.setActiveScreen(new InstructionsScreen());
            }
        });

        Table uiTable = new Table();
        uiTable.setFillParent(true);
        uiTable.add(titleLabel).padBottom(40);
        uiTable.row();
        uiTable.add(startButton).padBottom(20);
        uiTable.row();
        uiTable.add(instructionsButton);

        uiStage.addActor(uiTable);
    }
}
