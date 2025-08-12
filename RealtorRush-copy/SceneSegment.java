public class SceneSegment {
    public String text;
    public BaseActor actor;
    public String animationName;
    public float duration;

    public SceneSegment(String t, BaseActor a, String anim, float d) {
        text = t;
        actor = a;
        animationName = anim;
        duration = d;
    }

    public SceneSegment(String t, float d) {
        this(t, null, null, d);
    }
}
