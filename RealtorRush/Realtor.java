public class Realtor extends BaseActor {
    private Animation<TextureRegion> walkAnimation;
    private float speed = 200;

    public Realtor(float x, float y, Stage s) {
        super(x, y, s);

        String[] fileNames = {
            "realtor1.png", "realtor2.png", "realtor3.png", "realtor4.png"
        };

        walkAnimation = loadAnimationFromFiles(fileNames, 0.1f, true);
        setAnimation(walkAnimation);
        setBoundaryPolygon(8);
    }

    @Override
    public void act(float dt) {
        super.act(dt);

        float dx = 0;
        float dy = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) dx -= speed * dt;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) dx += speed * dt;
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) dy += speed * dt;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) dy -= speed * dt;

        moveBy(dx, dy);
        applyPhysics(dt);
        boundToWorld();
        alignCamera();
    }
}

