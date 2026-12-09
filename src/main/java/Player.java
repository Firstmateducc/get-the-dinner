import zero.GameApp;
import zero.ImageRegion;

public class Player {
    private final ImageRegion sprite;
    private final int speed = 100;
    private final int jump = 50;
    private final int height = 50;
    private final int width = 50;

    private double x = 220;
    private double y = 100;
    
    public Player(ImageRegion sprite){
        this.sprite = sprite;
    }

    public void update(double horizontal, double vertical, double seconds, double canvasWidth, double canvasHeight){
        x += horizontal * speed * seconds;
        y += vertical * jump * seconds;
        x = Math.max(5, Math.min(x, canvasWidth - sprite.width()));
        y = Math.max(5, Math.min(y, canvasHeight - sprite.height()));
    }

    public void draw(GameApp game){
        game.image(sprite, x, y, width, height);
    }
}
