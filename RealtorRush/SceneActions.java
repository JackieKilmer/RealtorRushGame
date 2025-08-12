
public class SceneActions {
    public static void startScene(BaseScreen screen) {
        // Example: fade in background
        for (BaseActor actor : BaseActor.getList(screen.mainStage, "Background")) {
            actor.addAction(Actions.sequence(
                Actions.alpha(0),
                Actions.fadeIn(1)
            ));
        }

        // Example: show dialog box after delay
        screen.uiStage.addAction(Actions.sequence(
            Actions.delay(2),
            Actions.run(() -> {
                Skin skin = new Skin(Gdx.files.internal("uiskin.json"));
                DialogBox dialog = new DialogBox(
                    "Welcome to the neighborhood!\nCollect all properties to win.",
                    skin,
                    null
                );
                screen.uiStage.addActor(dialog);
            })
        ));
    }

    public static void endScene(BaseScreen screen) {
        // Example: fade out and switch to win screen
        screen.uiStage.addAction(Actions.sequence(
            Actions.delay(1),
            Actions.run(() -> BaseGame.setActiveScreen(new WinScreen()))
        ));
    }
}
