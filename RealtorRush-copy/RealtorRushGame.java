public class RealtorRushGame extends BaseGame {
    @Override
    public void create() {
        super.create();
        setActiveScreen(new RealtorRushLevel());
    }
}

