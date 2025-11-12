import java.awt.*;

public class Shot {
    private int x, y;
    private int width, height;
    private int speed; 
    private Image shotImage;

    public Shot(int x, int y) {
        this(x, y, 10, AssetManager.getImage("bullet"));
}

    public Shot(int x, int y, int speed, Image shotImage) {
        this.x = x;
        this.y = y;
        this.width = 10;
        this.height = 20;
        this.speed = speed;
        this.shotImage = shotImage;
    }

    public void update() {
        y -= speed; 
    }

    public void draw(Graphics g) {
        if (shotImage != null) {
            g.drawImage(shotImage, x, y, width, height, null);
        } else {
            g.setColor(Color.RED);
            g.fillRect(x, y, width, height);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public int getY() {
        return y;
    }
    
    // Required by GamePanel.java to differentiate player vs enemy shots
    public int getSpeed() {
        return speed;
    }
}