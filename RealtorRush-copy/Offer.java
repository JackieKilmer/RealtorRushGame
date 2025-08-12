public class Offer extends BaseActor {
    public Offer(float x, float y, Stage s) {
        super(x, y, s);

        String[] fileNames = {
            "offer1.png", "offer2.png", "offer3.png", "offer4.png"
        };

        Animation<TextureRegion> offerAnim = loadAnimationFromFiles(fileNames, 0.2f, true);
        setAnimation(offerAnim);
        setBoundaryPolygon(6);
    }
}
