public class DialogBox extends Table {
    private Label dialogLabel;
    private TextButton closeButton;

    public DialogBox(String message, Skin skin, Runnable onCloseAction) {
        super(skin);
        setBackground(skin.newDrawable("white", Color.DARK_GRAY));
        pad(20);
        setWidth(500);
        setPosition(150, 200); // Adjust as needed

        dialogLabel = new Label(message, skin);
        dialogLabel.setWrap(true);
        dialogLabel.setAlignment(Align.center);
        dialogLabel.setFontScale(1.2f);

        closeButton = new TextButton("Close", skin);
        closeButton.addListener(new ChangeListener() {
            public void changed(ChangeEvent event, Actor actor) {
                remove(); // Remove dialog from stage
                if (onCloseAction != null) {
                    onCloseAction.run();
                }
            }
        });

        add(dialogLabel).width(460).padBottom(20);
        row();
        add(closeButton).center();
    }
}
