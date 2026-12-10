import zero.ui.Label;
import zero.GameApp;
import zero.ImageRegion;

public class Main extends GameApp {
    private ImageRegion playerSprite;
    private Player player;
    

    @Override public void settings() {
        size(500,500);
        title("Get the Dinner");
        }

    public void setup() {
        player = new Player();

    }

    public static void main(String[] args) { launch(args); }
}
