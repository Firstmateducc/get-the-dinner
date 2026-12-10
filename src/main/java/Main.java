import zero.ui.Label;
import zero.GameApp;
import zero.ImageRegion;
import zero.Color;

public class Main extends GameApp {
    private ImageRegion playerSprite;
    private Player player;
    

    @Override public void settings() {
        size(500,500);
        title("Get the Dinner");
        }

    public void setup() {
        var playerImg = loadImage("monkey.png");
        playerSprite = imageRegion(playerImg, 0, 0, 34, 28);
        player = new Player(playerSprite);

    }

    @Override public void draw(){
        background(Color.rgb(0, 126, 0));
        player.draw(this);
    }

    public static void main(String[] args) { launch(args); }
}
