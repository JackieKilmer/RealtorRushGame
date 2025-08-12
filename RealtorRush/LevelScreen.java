public class LevelScreen extends BaseScreen {
    private Realtor realtor;
    private ArrayList<BaseActor> propertyList;
    private BaseActor background;
    private Label scoreLabel;
    private int score;

    @Override
    public void create() {
        background = new BaseActor(0, 0, mainStage);
        background.loadTexture("neighborhood.png");
        background.setSize(800, 600);

        realtor = new Realtor(100, 100, mainStage);

        propertyList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            float x = MathUtils.random(50, 750);
            float y = MathUtils.random(50, 550);
            Property p = new Property(x, y, mainStage);
            propertyList.add(p);
        }

        score = 0;
        scoreLabel = new Label("Properties Collected: 0", BaseGame.labelStyle);
        uiStage.addActor(scoreLabel);
        scoreLabel.setPosition(20, 560);
    }

    @Override
    public void render(float dt) {
        super.render(dt);

        for (BaseActor p : propertyList) {
            if (realtor.overlaps(p) && p.isVisible()) {
                p.setVisible(false);
                score++;
                scoreLabel.setText("Properties Collected: " + score);
            }
        }

        if (score == propertyList.size()) {
            BaseGame.setActiveScreen(new WinScreen());
        }
    }
}
