import java.awt.Graphics;
import java.awt.Image;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;

public class AssetManager {
    private static Map<String, Image> images = new HashMap<>();

    public static void loadAssets() {
        images.put("player", loadImage("assets/player.png"));
    images.put("bullet", loadImage("assets/bullet.png"));
        images.put("title", loadImage("assets/title.png"));

    for (int i = 1; i <= 4; i++) {
            images.put("background" + i, loadImage("assets/background" + i + ".png"));
        }

    Image enemyImage = loadImage("assets/enemy1.png");
        if (enemyImage == null) {
         enemyImage = createFallbackImage(50, 50, Color.RED);
            System.out.println("Using fallback for enemy.png");
        }

    Image enemy2Image = loadImage("assets/enemy2.png");
        if (enemy2Image == null) {
         enemy2Image = createFallbackImage(50, 50, Color.YELLOW);
            System.out.println("Using fallback for enemy2.png");
        }
        
    Image enemy3Image = loadImage("assets/enemy3.png");
        if (enemy3Image == null) {
        enemy3Image = createFallbackImage(50, 50, Color.BLUE);
            System.out.println("Using fallback for enemy3.png");
        }

    
        Image enemy4Image = loadImage("assets/enemy4.png");
         if (enemy4Image == null) {
            enemy4Image = createFallbackImage(50, 50, Color.GREEN);
            System.out.println("Using fallback for enemy4.png");
        }

    
        images.put("enemy1", enemyImage); 
         images.put("enemy2", enemy2Image); 
    images.put("enemy3", enemy3Image); 
        images.put("enemy4", enemy4Image); 
    }

    private static Image loadImage(String path) {
        try {
            ImageIcon icon = new ImageIcon(path);
        if (icon.getImageLoadStatus() != java.awt.MediaTracker.COMPLETE) {
    System.err.println("Failed to properly load image: " + path);
            return null;

            }

            return icon.getImage();
        } catch (Exception e) {
            System.err.println("Error loading image: " + path);
            return null;
        }
    }

    public static Image getImage(String key) {
        Image img = images.get(key);
        if (img == null) {
            System.err.println("No image found for key: " + key + ", using fallback");
            return createFallbackImage(50, 50, Color.MAGENTA);
        }
        return img;
    }
    
    private static Image createFallbackImage(int width, int height, Color color) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    Graphics g = image.getGraphics();
    g.setColor(color);
        g.fillRect(0, 0, width, height);
        g.dispose();
    return image;
    }
}
