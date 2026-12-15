import zero.GameApp;
import zero.ImageRegion;

public class Player {
    private final ImageRegion sprite;
    private final int speed = 200;
    private final int jump = 50;
    private final int width = 51;
    private final int height = 42;
    private final int padding = 5;

    private double x = 220;
    private double y = 400;
    
    public Player(ImageRegion sprite){
        this.sprite = sprite;
    }

    public void update(double horizontal, double vertical, double seconds, double canvasWidth, double canvasHeight){
        x += horizontal * speed * seconds;
        y += vertical * jump * seconds;
        x = Math.max(padding, Math.min(x, canvasWidth - width - padding));
        y = Math.max(padding, Math.min(y, canvasHeight - height - padding));
    }

    public boolean touchingTop(){
        if(y <= padding) return true;
        else return false;
    }

    public boolean touches(double otherX, double otherY, double otherWidth, double otherHeight){
        return x + otherWidth >= otherX && x <= otherX + otherWidth && y + otherHeight >= otherY && y <= otherY + otherHeight;
    }

    public void draw(GameApp game){
        game.image(sprite, x, y, width, height);
    }
}
