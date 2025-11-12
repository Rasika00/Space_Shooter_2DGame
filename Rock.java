// Rock.java
import java.awt.*;
import java.util.Random;

public class Rock {
    private int x, y;
    private int width, height;
    private int speed;
    private Image rockImage;
    private Random rand;

    public Rock(int x, int y, int speed, Random rand) {
        this(x, y, speed, rand, "enemy");
    }

    
    public Rock(int x, int y, int speed, Random rand, String imageKey) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.rand = rand;
        // size get randomly
        this.width = 40 + rand.nextInt(21); 
        this.height = this.width;
        // get enemy images from AssetManager
        this.rockImage = AssetManager.getImage(imageKey); 
        
        System.out.println("Created rock with image: " + imageKey + 
                         " at (" + x + "," + y + ")");
        
        
    }
    public void update() {
        y += speed;
        }
    

    public void draw(Graphics g) {
        if (rockImage != null) {
            g.drawImage(rockImage, x, y, width, height,null);
        } else {
            // the image not showing then show MAGENTA rectangle
            g.setColor(Color.MAGENTA);
        g.fillRect(x, y, width, height);
        g.setColor(Color.WHITE);
            g.drawString("X", x + width/2 - 5, y + height/2 + 5); 
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}