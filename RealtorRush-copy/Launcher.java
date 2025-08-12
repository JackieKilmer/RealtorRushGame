import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

public class Launcher {
    public static void main(String[] args) {
        LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
        config.title = "Realtor Rush";
        config.width = 800;
        config.height = 600;
        config.foregroundFPS = 60;
        config.resizable = false;

        new LwjglApplication(new RealtorRushGame(), config);
    }
}
