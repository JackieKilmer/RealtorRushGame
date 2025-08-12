public class SetTextAction extends Action {
    private String text;
    private Label label;

    public SetTextAction(String t, Label l) {
        text = t;
        label = l;
    }

    @Override
    public boolean act(float dt) {
        label.setText(text);
        return true; // Action completes immediately
    }
}
