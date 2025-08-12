public class BaseActor extends Actor {
    protected Texture texture;
    protected Rectangle boundary;
    protected float speed;

    public BaseActor(float x, float y, Stage s) {
        setPosition(x, y);
        boundary = new Rectangle();
        s.addActor(this);
    }

    public void loadTexture(String fileName) {
        texture = new Texture(fileName);
        setSize(texture.getWidth(), texture.getHeight());
        boundary.setSize(getWidth(), getHeight());
    }

    public void setSpeed(float s) {
        speed = s;
    }

    public float getSpeed() {
        return speed;
    }

    public boolean overlaps(BaseActor other) {
        return boundary.overlaps(other.boundary);
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(texture, getX(), getY());
    }

    @Override
    public void act(float dt) {
        boundary.setPosition(getX(), getY());
    }
}

