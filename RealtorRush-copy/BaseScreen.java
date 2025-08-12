public abstract class BaseScreen extends ScreenAdapter {
    protected Stage mainStage;
    protected Stage uiStage;

    public BaseScreen() {
        mainStage = new Stage(new StretchViewport(800, 600));
        uiStage = new Stage(new StretchViewport(800, 600));
        create();
    }

    public abstract void create();

    @Override
    public void render(float dt) {
        mainStage.act(dt);
        uiStage.act(dt);
        mainStage.draw();
        uiStage.draw();
    }
}
