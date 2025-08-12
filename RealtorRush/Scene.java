public class Scene extends BaseActor {
    public Scene(float x, float y, Stage s) {
        super(x, y, s);
        loadTexture("neighborhood.png"); // Replace with your background image
        setSize(800, 600); // Match your viewport or level size
        setBoundaryRectangle();
    }

    public void populateScene(Stage mainStage) {
        // Add properties to collect
        for (int i = 0; i < 10; i++) {
            Property p = new Property(MathUtils.random(50, 750), MathUtils.random(50, 550), mainStage);
        }

        // Add obstacles or NPCs if needed
        // Example: new Distraction(MathUtils.random(100, 700), MathUtils.random(100, 500), mainStage);
    }
}
