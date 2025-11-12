import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;


public class GamePanel extends JPanel implements ActionListener, KeyListener, MouseListener, MouseMotionListener {

    private enum GameState { MENU, PLAYING, GAME_OVER, PAUSED }
private enum Difficulty { EASY, HARD }
  private enum ControlType { KEYBOARD, MOUSE }

    private GameState currentGameState = GameState.MENU;
private Difficulty currentDifficulty = Difficulty.EASY;
private ControlType currentControlType = ControlType.KEYBOARD;
    private int menuSelection = 0; 

    private Spaceship spaceship;

    private final CopyOnWriteArrayList<Shot> shots = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<Rock> rocks = new CopyOnWriteArrayList<>();
    private final Random random = new Random();

    private int currentLevel = 1;
    private int rockSpawnRate;
    private int rockSpeed;
    private int startingLives;
    private int lives;
    private int score;

    private boolean isInvincible = false;
    private int invincibilityCounter = 0;
    private int shotCooldownCounter = 0;

   
    private boolean movingLeft, movingRight, movingUp, movingDown, firing;

    private final Timer gameTimer;
    private final int BASE_WIDTH = 800;
    private final int BASE_HEIGHT = 600;
    
    private JFrame gameFrame;
    private boolean isFullscreen = false;
    private Rectangle originalBounds; 


    public GamePanel(JFrame frame) {
        this.gameFrame = frame;
        
        AssetManager.loadAssets();
        SoundManager.loadSounds();

        setFocusable(true);
    addKeyListener(this);
    addMouseListener(this);
    addMouseMotionListener(this);
        
      
        gameTimer = new Timer(16, this);
        
        SoundManager.loopSound("menu_music");
    }


    private void startGame() {
    currentLevel = 1;
    score = 0;
    startLevel();
    }
    
    private void startLevel() {
   
        if (currentDifficulty == Difficulty.EASY) {
            rockSpawnRate = 2 + (currentLevel - 1);
        rockSpeed = 2 + (currentLevel - 1);
            startingLives = 5;

        } else {
        rockSpawnRate = 4 + (currentLevel - 1);
            rockSpeed = 4 + (currentLevel - 1);
            startingLives = 3;
        }

    
        spaceship = new Spaceship(BASE_WIDTH / 2 - 25, BASE_HEIGHT - 100);
        shots.clear();
        rocks.clear();
        isInvincible = false;
        
        // lifes get reseet
        if (currentLevel == 1) {
            lives = startingLives;
        }

        currentGameState = GameState.PLAYING;
        SoundManager.stopSound("menu_music");
        gameTimer.start();
    }

    //Drawing/Rendering 

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

    String bgKey = "background1";
        if (currentGameState != GameState.MENU) {
            bgKey = "background" + Math.min(currentLevel, 4);
        }
        g.drawImage(AssetManager.getImage(bgKey), 0, 0, getWidth(), getHeight(), null);


    AffineTransform originalTransform = g2d.getTransform();
        
        int panelWidth = getWidth();
        int panelHeight = getHeight();
    float scaleFactor = Math.min((float) panelWidth / BASE_WIDTH, (float) panelHeight / BASE_HEIGHT);
        
        int gameWidth = (int) (BASE_WIDTH * scaleFactor);
        int gameHeight = (int) (BASE_HEIGHT * scaleFactor);
        int offsetX = (panelWidth - gameWidth) / 2;
        int offsetY = (panelHeight - gameHeight) / 2;

        // Apply centering and scaling
        g2d.translate(offsetX, offsetY);
        g2d.scale(scaleFactor, scaleFactor);

        switch (currentGameState) {
            case MENU:
                drawMenuScreen(g);
                break;
        case PLAYING:
        case PAUSED:
                drawGame(g);
                if (currentGameState == GameState.PAUSED) {
                    drawPausedScreen(g);
                }
                break;
            case GAME_OVER:
                drawGameOverScreen(g);
                break;
        }

        g2d.setTransform(originalTransform);
    }

    private void drawMenuScreen(Graphics g) {
        g.drawImage(AssetManager.getImage("title"), (BASE_WIDTH - 400) / 2, 100, 400, 100, null);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Copperplate Gothic Bold", Font.BOLD, 32));
        
    g.drawString("DIFFICULTY: < " + currentDifficulty + " >", 170, 300);
    g.drawString("CONTROLS  : < " + currentControlType + " >", 170, 350);
    g.drawString("START GAME", 300, 400);

        // BORDER around select text
        g.setColor(Color.YELLOW);
        g.drawRect(150, 265 + (menuSelection * 50), 550, 40); 

        // Instructions
        g.setColor(Color.WHITE);
        g.setFont(new Font("Roboto", Font.BOLD, 16));
        g.drawString("Using ARROW UP, DOWN, LEFT, RIGHT and MOUSE to moving ", 190, 450);
        g.drawString("NUMPAD 0, RIGHT CONTROL, LEFT MOUSE for shooting ", 208, 480);
        g.drawString("Press SPACE to toggle Fullscreen.", 280, 510);
    }

    private void drawGame(Graphics g) {
        // Draw the spaceship
        if (!isInvincible || (invincibilityCounter / 6) % 2 == 0) {
            spaceship.draw(g);
        }

        // show active shots and rocks
        for (Shot shot : shots) shot.draw(g);
        for (Rock rock : rocks) rock.draw(g);

        // show the Score, Lives, Levels
        g.setColor(Color.WHITE);
        g.setFont(new Font("Roboto", Font.BOLD, 20));
        g.drawString("Score: " + score, -120, 30);
        g.drawString("Lives: " + lives, -120, 60);
        g.drawString("Level: " + currentLevel, -120, 90);

        // level up message
        if (score >= 200 && score < 250 && currentLevel < 4) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Copperplate Gothic Bold", Font.BOLD, 26));
            g.drawString("LEVEL UP SOON!", BASE_WIDTH/2 - 80, 150);
        }
    }

    private void drawPausedScreen(Graphics g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(0, 0, BASE_WIDTH, BASE_HEIGHT);

    g.setColor(Color.WHITE);
    g.setFont(new Font("Copperplate Gothic Bold", Font.BOLD, 64));
    g.drawString("PAUSED", 270, BASE_HEIGHT / 3);

        g.setFont(new Font("Copperplate Gothic Bold", Font.BOLD, 24));
     g.drawString("Press ESC to Resume", 270, BASE_HEIGHT / 2 + 58);
        g.drawString("Press ENTER to return to Menu", 200, BASE_HEIGHT / 2 + 30);
    }

    private void drawGameOverScreen(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Copperplate Gothic Bold", Font.BOLD, 64));
        g.drawString("GAME OVER", 180, 250);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Copperplate Gothic Bold", Font.PLAIN, 24));
        g.drawString("Final Score: " + score, 300, 300);
        g.drawString("Press M to return to Menu", 220, 330);
    }

    // Game Logics

    @Override
    public void actionPerformed(ActionEvent e) {
        if (currentGameState == GameState.PLAYING) {
            updateGame();
        }
        repaint(); 
    }
    
    private void updateGame() {
        
        if (isInvincible) {
            invincibilityCounter--;
            if (invincibilityCounter <= 0) isInvincible = false;
        }

        // keyboard movement 
        if (currentControlType == ControlType.KEYBOARD) {
            int speed = 5;
            if (movingLeft) spaceship.setX(Math.max(0, spaceship.getX() - speed));
            if (movingRight) spaceship.setX(Math.min(BASE_WIDTH - spaceship.getWidth(), spaceship.getX() + speed));
            if (movingUp) spaceship.setY(Math.max(0, spaceship.getY() - speed));
            if (movingDown) spaceship.setY(Math.min(BASE_HEIGHT - spaceship.getHeight(), spaceship.getY() + speed));
        }

        if (firing && shotCooldownCounter <= 0) {
            shots.add(new Shot(spaceship.getX() + spaceship.getWidth() / 2 - 5, spaceship.getY()));
            SoundManager.playSound("shoot");
            shotCooldownCounter = 10;
        }
        if (shotCooldownCounter > 0) shotCooldownCounter--;

        
    for (Shot shot : shots) {
        shot.update();
    }
        for (Rock rock : rocks) {
            rock.update();
            
        }
        if (random.nextInt(100) < rockSpawnRate) {
            String enemyImageKey = "enemy" + Math.min(currentLevel, 4);
            rocks.add(new Rock(random.nextInt(BASE_WIDTH - 50), -50, rockSpeed, random, enemyImageKey));
        }

        // Clean up shots that have left the screen
        shots.removeIf(shot -> shot.getY() < 0 || shot.getY() > BASE_HEIGHT);
        
        checkCollisions();
        checkLevelProgress();
    }
    
    private void checkLevelProgress() {
        // after we hit 250 , the level is up
        if (currentLevel < 4 && score >= 250) {
            SoundManager.playSound("level_up");
            score = 0; 
            currentLevel++;
            startLevel();
        }
    }

    private void checkCollisions() {
        // Iterate through all shots and check for hits
        Iterator<Shot> shotIter = shots.iterator();
        while (shotIter.hasNext()) {
            Shot shot = shotIter.next();
            
            //  shot hitting a rock
            if (shot.getSpeed() > 0) {
                Iterator<Rock> rockIter = rocks.iterator();
                while (rockIter.hasNext()) {
                    Rock rock = rockIter.next();
                    if (shot.getBounds().intersects(rock.getBounds())) {
                        SoundManager.playSound("explosion");
                        shots.remove(shot);
                        rocks.remove(rock);
                        score += 10;
                        break; 
                    }
                }
            }
        }
        
        // Check for rocks hitting the player directly
        Iterator<Rock> rockIter = rocks.iterator();
        while (rockIter.hasNext()) {
            Rock rock = rockIter.next();
            
            if (!isInvincible && rock.getBounds().intersects(spaceship.getBounds())) {
                SoundManager.playSound("explosion");
                rocks.remove(rock);
                handlePlayerHit();
            }
        }
    }

    // player takes damage
    private void handlePlayerHit() {
        lives--;
        if (lives <= 0) {
            currentGameState = GameState.GAME_OVER;
            SoundManager.playSound("gameover");
            gameTimer.stop();
    } else {
        isInvincible = true;
        invincibilityCounter = 90;
        }
    }
    
    private void toggleFullscreen() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();

        if (isFullscreen) {
            // Exit fullscreen mode and restore the window
            if (gd.getFullScreenWindow() != null) {
                gd.setFullScreenWindow(null);
            }
        gameFrame.dispose();
        gameFrame.setUndecorated(false);
        if (originalBounds != null) {
           gameFrame.setBounds(originalBounds);
            }
            gameFrame.setVisible(true);
            isFullscreen = false;
        } else {
            // Enter fullscreen mode
            originalBounds = gameFrame.getBounds();
            gameFrame.dispose();
            gameFrame.setUndecorated(true);
            gameFrame.setResizable(false);
            gd.setFullScreenWindow(gameFrame);
            isFullscreen = true;
        }
        
        requestFocusInWindow(); 
    }

    // Key Events

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        // fullscreen only works if not in PLAYING state
        if (key == KeyEvent.VK_SPACE && currentGameState != GameState.PLAYING) {
            toggleFullscreen();
            return;
        }
 if (key == KeyEvent.VK_ESCAPE) {
         if (currentGameState == GameState.PLAYING) {
            currentGameState = GameState.PAUSED;
             gameTimer.stop();
         } else if (currentGameState == GameState.PAUSED) {
            currentGameState = GameState.PLAYING;
            gameTimer.start();
            }
            repaint();
            return;
        }
        
        if (key == KeyEvent.VK_ENTER && currentGameState == GameState.PAUSED) {
            returnToMenu();
            return;
        }

        // keys
        if (currentGameState == GameState.PLAYING && currentControlType == ControlType.KEYBOARD) {
            if (key == KeyEvent.VK_LEFT) movingLeft = true;
            if (key == KeyEvent.VK_RIGHT) movingRight = true;
            if (key == KeyEvent.VK_UP) movingUp = true;
            if (key == KeyEvent.VK_DOWN) movingDown = true;
            if (key == KeyEvent.VK_CONTROL || key == KeyEvent.VK_NUMPAD0) firing = true;
        } else if (currentGameState == GameState.MENU) {
            handleMenuInput(key);
        } else if (currentGameState == GameState.GAME_OVER) {
            if (key == KeyEvent.VK_M) returnToMenu(); 
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        // Release movement flags
        if (currentControlType == ControlType.KEYBOARD) {
            if (key == KeyEvent.VK_LEFT) movingLeft = false;
            if (key == KeyEvent.VK_RIGHT) movingRight = false;
            if (key == KeyEvent.VK_UP) movingUp = false;
            if (key == KeyEvent.VK_DOWN) movingDown = false;
            if (key == KeyEvent.VK_CONTROL || key == KeyEvent.VK_NUMPAD0) firing = false;
        }
    }

    private void handleMenuInput(int key) {
        if (key == KeyEvent.VK_UP) {
          
            menuSelection = (menuSelection - 1 + 3) % 3;
            repaint();
        } else if (key == KeyEvent.VK_DOWN) {
            menuSelection = (menuSelection + 1) % 3;
            repaint();
        } else if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT) {
            if (menuSelection == 0) {
                currentDifficulty = (currentDifficulty == Difficulty.EASY) ? Difficulty.HARD : Difficulty.EASY;
            } else if (menuSelection == 1) {
                currentControlType = (currentControlType == ControlType.KEYBOARD) ? ControlType.MOUSE : ControlType.KEYBOARD;
            }
            repaint();
        } else if (key == KeyEvent.VK_ENTER) {
            if (menuSelection == 2) {
                startGame();
            }
        }
    }
    
    private void returnToMenu() {
        currentGameState = GameState.MENU;
        gameTimer.stop();
        SoundManager.loopSound("menu_music");
        repaint();
    }

    //mouse hadling

    @Override
    public void mousePressed(MouseEvent e) {
        if (currentGameState == GameState.PLAYING && currentControlType == ControlType.MOUSE) {
            firing = true;
        }
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        if (currentControlType == ControlType.MOUSE) {
            firing = false;
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
       if (currentGameState == GameState.PLAYING && currentControlType == ControlType.MOUSE) {
            
            // back into the BASE_WIDTH/BASE_HEIGHT game space.
            float scaleFactor = Math.min((float) getWidth() / BASE_WIDTH, (float) getHeight() / BASE_HEIGHT);
            int offsetX = (getWidth() - (int)(BASE_WIDTH * scaleFactor)) / 2;
            int offsetY = (getHeight() - (int)(BASE_HEIGHT * scaleFactor)) / 2;
            
            int mouseX = (int) ((e.getX() - offsetX) / scaleFactor);
            int mouseY = (int) ((e.getY() - offsetY) / scaleFactor);

            // Center the spaceship on the mouse position
            spaceship.setX(mouseX - spaceship.getWidth() / 2);
            spaceship.setY(mouseY - spaceship.getHeight() / 2);
        }
        else if (currentGameState == GameState.MENU) {
        int x = e.getX();
        int y = e.getY();
        
       
        float scaleFactor = Math.min((float) getWidth() / BASE_WIDTH, (float) getHeight() / BASE_HEIGHT);
        int offsetX = (getWidth() - (int)(BASE_WIDTH * scaleFactor)) / 2;
        int offsetY = (getHeight() - (int)(BASE_HEIGHT * scaleFactor)) / 2;
        
        int gameX = (int) ((x - offsetX) / scaleFactor);
        int gameY = (int) ((y - offsetY) / scaleFactor);

        
        final int OPTION_LEFT = 240;
        final int OPTION_RIGHT = 560;
        final int OPTION_TOP = 275;
        final int OPTION_BOTTOM = 415; // Bottom of 'START GAME' box

        if (gameX >= OPTION_LEFT && gameX <= OPTION_RIGHT && 
            gameY >= OPTION_TOP && gameY <= OPTION_BOTTOM) {
            
            
            int newSelection;
            if (gameY < 325) { // DIFFICULTY
                newSelection = 0;
            } else if (gameY < 375) { // CONTROLS
                newSelection = 1;
            } else { // START GAME
                newSelection = 2;
            }
            
         
            if (newSelection != menuSelection) {
                menuSelection = newSelection;
                repaint();
            }
        } 
    }
    }
    @Override public void keyTyped(KeyEvent e) {}
     @Override public void mouseClicked(MouseEvent e) {
        if (currentGameState == GameState.MENU) {
        int x = e.getX();
        int y = e.getY();
        
        float scaleFactor = Math.min((float) getWidth() / BASE_WIDTH, (float) getHeight() / BASE_HEIGHT);
        int offsetX = (getWidth() - (int)(BASE_WIDTH * scaleFactor)) / 2;
        int offsetY = (getHeight() - (int)(BASE_HEIGHT * scaleFactor)) / 2;
        
        int gameX = (int) ((x - offsetX) / scaleFactor);
        int gameY = (int) ((y - offsetY) / scaleFactor);
        
      
        final int OPTION_LEFT = 240;
        final int OPTION_WIDTH = 320;
        final int OPTION_HEIGHT = 40;

  
        if (gameX >= OPTION_LEFT && gameX <= OPTION_LEFT + OPTION_WIDTH) {
            
           
            if (gameY >= 275 && gameY <= 275 + OPTION_HEIGHT) {
            
                currentDifficulty = (currentDifficulty == Difficulty.EASY) ? Difficulty.HARD : Difficulty.EASY;
            } 
            
        
            else if (gameY >= 325 && gameY <= 325 + OPTION_HEIGHT) {
                
                currentControlType = (currentControlType == ControlType.KEYBOARD) ? ControlType.MOUSE : ControlType.KEYBOARD;
            } 
            
           
            else if (gameY >= 375 && gameY <= 375 + OPTION_HEIGHT) {
               
                startGame();
            }
            
            repaint();
        }
    }
     }
         @Override public void mouseEntered(MouseEvent e) {}
         @Override public void mouseExited(MouseEvent e) {}
        @Override public void mouseDragged(MouseEvent e) {}
}