import java.util.concurrent.ThreadLocalRandom;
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
    private ScoreDisplay score;
    private int points;
    private double timer = 0;
    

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
            new Banana(bananaSprite, ThreadLocalRandom.current().nextInt(5, (int) width() - 48), ThreadLocalRandom.current().nextInt(5, (int) height() - 127)),
            new Banana(bananaSprite, ThreadLocalRandom.current().nextInt(5, (int) width() - 48), ThreadLocalRandom.current().nextInt(5, (int) height() - 127)),
            new Banana(bananaSprite, ThreadLocalRandom.current().nextInt(5, (int) width() - 48), ThreadLocalRandom.current().nextInt(5, (int) height() - 127))
        };
        score = new ScoreDisplay();
        score.setCaption("Score");
        controls(score.view());

    }

    @Override public void update(double seconds){
        timer += seconds;
        int horizontal = input.horizontal();
        int vertical = input.vertical();

        //movement parameters
        double maxSpeed = 16;
        double moveAccel = 18;
        double moveDeccel = 8;
        double jumpPower = 8;
        double gravity = 13;
        double maxFall = 20;

        if(horizontal != 0){ // horizontal movement
            hVelocity += horizontal * moveAccel * seconds;
            hVelocity = Math.max(-maxSpeed, Math.min(maxSpeed, horizontal));
        }else{
            if(hVelocity > 0){
                hVelocity = Math.max(0, hVelocity - moveDeccel * seconds);
            }else if(hVelocity < 0){
                hVelocity = Math.min(0, hVelocity + moveDeccel * seconds);
            }
        }
        if(vertical == 1 && timer >= 0.3){ // vertical movement
            vVelocity = -jumpPower;
            timer = 0;
        }else{
            if(player.touchingTop()){
                vVelocity = 0;
            }
            vVelocity += gravity * seconds;
            vVelocity = Math.min(maxFall, vVelocity);
        }
        player.update(hVelocity, vVelocity,  seconds, width(), height());

        for(Banana banana : bananas){
            if(banana.touches(player)){
                points++;
                score.setScore(points);
                int spawnX = ThreadLocalRandom.current().nextInt(5, (int) width() - 5 - banana.getWidth());
                int spawnY = ThreadLocalRandom.current().nextInt(5, (int) height() - 100 - banana.getHeight());
                banana.move(spawnX, spawnY);
            }
        }

    }

    @Override public void draw(){
        background(Color.rgb(0, 126, 0));
        player.draw(this);
        for(Banana banana : bananas){banana.draw(this);}
    }

    public static void main(String[] args) { launch(args); }
}
