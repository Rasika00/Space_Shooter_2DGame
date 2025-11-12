import java.awt.*;

public class Spaceship {
    private int x, y;
    private int width, height;
    private Image spaceshipImage;

    public Spaceship(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 70;
        this.height = 100;
        this.spaceshipImage = AssetManager.getImage("player");
    }

    public void draw(Graphics g) {
        if (spaceshipImage != null) {
            g.drawImage(spaceshipImage, x, y, width, height, null);
        } else {
            g.setColor(Color.BLUE);
            g.fillRect(x, y, width, height);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
    
  
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}