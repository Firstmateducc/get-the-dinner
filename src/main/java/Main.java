import zero.ui.Label;
import zero.GameApp;
import zero.ImageRegion;
import zero.Color;

public class Main extends GameApp {
    private ImageRegion playerSprite;
    private ImageRegion bananaSprite;
    private Player player;
    private PlayerInput input;
    private double hVelocity;
    private double vVelocity;
    private Banana[] bananas;

    private int score;
    

    @Override public void settings() {
        size(500,500);
        title("Get the Dinner");
        }

    public void setup() {
        var playerImg = loadImage("monkey.png");
        var bananaImg = loadImage("banana.png");
        playerSprite = imageRegion(playerImg, 0, 0, 34, 28);
        bananaSprite = imageRegion(bananaImg, 0, 0, 27, 17);
        player = new Player(playerSprite);
        input = new PlayerInput(this);
        bananas = new Banana[]{
            new Banana(bananaSprite, 200, 200),
            new Banana(bananaSprite, 100, 100)
        };

        

    }

    @Override public void update(double seconds){
        int horizontal = input.horizontal();
        int vertical = input.vertical();

        double maxSpeed = 16;
        double moveAccel = 18;
        double moveDeccel = 8;
        double jumpPower = 400;
        double gravity = 9.8;
        double maxFall = 20;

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
        
        if(vertical == 1){
            vVelocity = -jumpPower * seconds;
        }else{
            if(player.touchingTop()){
                vVelocity = 0;
            }
            vVelocity += gravity * seconds;
            vVelocity = Math.min(maxFall, vVelocity);
        }

        player.update(hVelocity, vVelocity,  seconds, width(), height());
    }

    @Override public void draw(){
        background(Color.rgb(0, 126, 0));
        player.draw(this);
        for(Banana banana : bananas){banana.draw(this);}
    }

    public static void main(String[] args) { launch(args); }
}
