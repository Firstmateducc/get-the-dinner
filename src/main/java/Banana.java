import zero.GameApp;
import zero.ImageRegion;

public class Banana {
    private Double x;
    private double y;
    private final int width = 43;
    private final int height = 27;
    private final ImageRegion sprite;

    public Banana(ImageRegion sprite, double x, double y){
        this.sprite = sprite;
        this.x = x;
        this.y = y;
    }

    public boolean touches(Player player){
        return player.touches(x, y, width, height);
    }

    public void move(double x, double y){
        this.x = x;
        this.y = y;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public void draw(GameApp game){
        game.image(sprite, x, y, width, height);
    }

}
