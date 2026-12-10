import zero.ui.Label;
import zero.GameApp;
import zero.ImageRegion;
import zero.Color;

public class Main extends GameApp {
    private ImageRegion playerSprite;
    private Player player;
    private PlayerInput input;
    private double hVelocity;
    

    @Override public void settings() {
        size(500,500);
        title("Get the Dinner");
        }

    public void setup() {
        var playerImg = loadImage("monkey.png");
        playerSprite = imageRegion(playerImg, 0, 0, 34, 28);
        player = new Player(playerSprite);

    }

    @Override public void update(double seconds){
        int horizontal = input.horizontal();
        int vertical = input.vertical();

        double maxSpeed = 4;
        double moveAccel = 18;
        double moveDeccel = 8;
        double jumpPower = 5;
        double gravity = 3;

        if(horizontal != 0){
            hVelocity += horizontal * moveAccel * seconds;
            hVelocity = Math.max(-maxSpeed, Math.min(maxSpeed, horizontal));
        }else{
            if(hVelocity > 0){
                hVelocity = Math.max(0, hVelocity - moveDeccel * seconds);
            }else if(hVelocity < 0){
                hVelocity = Math.min(0, hVelocity + moveDeccel * seconds);
            }
        }
        player.update(hVelocity, seconds, width());
    }

    @Override public void draw(){
        background(Color.rgb(0, 126, 0));
        player.draw(this);
    }

    public static void main(String[] args) { launch(args); }
}
