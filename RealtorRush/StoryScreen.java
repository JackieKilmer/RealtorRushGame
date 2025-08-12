public class StoryScreen extends BaseScreen {
    @Override
    public void create() {
        Label storyLabel = new Label(
            "Welcome to Realtor Rush!\n\n" +
            "You're a fast-moving realtor in a booming market.\n" +
            "Your goal: collect properties before your competitors do.\n" +
            "Avoid distractions, close deals quickly, and rack up commissions!\n\n" +
            "Ready to make your fortune?",
            BaseGame.labelStyle
        );
        storyLabel.setWrap(true);
        storyLabel.setAlignment(Align.center);
        storyLabel.setFontScale(1.2f);

        TextButton continueButton = new TextButton("Continue", BaseGame.textButtonStyle);
        continueButton.addListener(new ChangeListener() {
            public void changed(ChangeEvent ce, Actor a) {
                BaseGame.setActiveScreen(new LevelScreen());
            }
        });

        Table uiTable = new Table();
        uiTable.setFillParent(true);
        uiTable.pad(50);
        uiTable.add(storyLabel).width(600).padBottom(40);
        uiTable.row();
        uiTable.add(continueButton);

        uiStage.addActor(uiTable);
    }
}
