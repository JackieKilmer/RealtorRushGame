
public class InterestRates extends BaseActor {
    private float speed;

    public InterestRates(float x, float y, Stage s) {
        super(x, y, s);
        loadTexture("interest_rate_icon.png"); // Replace with your asset
        setBoundaryPolygon(6);
        speed = 100;

        setMotionAngle(MathUtils.random(360));
        setSpeed(speed);
    }

    @Override
    public void act(float dt) {
        super.act(dt);
        applyPhysics(dt);
        boundToWorld();
        bounceOffWalls();
    }

    public void bounceOffWalls() {
        if (getX() <= 0 || getX() + getWidth() >= getStage().getViewport().getWorldWidth()) {
            setMotionAngle(180 - getMotionAngle());
        }
        if (getY() <= 0 || getY() + getHeight() >= getStage().getViewport().getWorldHeight()) {
            setMotionAngle(360 - getMotionAngle());
        }
    }
}
