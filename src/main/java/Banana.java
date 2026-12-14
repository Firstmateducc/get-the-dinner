import zero.GameApp;
import zero.ImageRegion;

public class Banana {
    private final Double x;
    private final double y;
    private final int width = 27;
    private final int height = 17;
    private final ImageRegion sprite;

    public Banana(ImageRegion sprite, double x, double y){
        this.sprite = sprite;
        this.x = x;
        this.y = y;
    }

    public boolean touches(Player player){
        return player.touches(x, y, width, height);
    }

    public void draw(GameApp game){
        game.image(sprite, x, y, width, height);
    }

}
