import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import javax.swing.*;

public class PacMan extends JPanel implements ActionListener, KeyListener {

    /* ===== Constants ===== */
    private final int rowCount = 21;
    private final int columnCount = 19;
    private final int tileSize = 32;

    private final int boardWidth = columnCount * tileSize;
    private final int boardHeight = rowCount * tileSize;

    /* ===== Assets ===== */
    private Image wallImage;
    private Image pacmanUp, pacmanDown, pacmanLeft, pacmanRight;
    private Image blueGhost, orangeGhost, pinkGhost, redGhost;

    /* ===== Game Objects ===== */
    private final HashSet<Block> walls = new HashSet<>();
    private final HashSet<Block> foods = new HashSet<>();
    private final HashSet<Ghost> ghosts = new HashSet<>();
    private Player pacman;

    /* ===== Game State ===== */
    private final Timer gameLoop;
    private final int score = 0;
    private final int lives = 3;
    private boolean gameOver = false;

    /* ===== Map ===== */
    private final String[] tileMap = {
        "XXXXXXXXXXXXXXXXXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X                 X",
        "X XX X XXXXX X XX X",
        "X    X       X    X",
        "XXXX XXXX XXXX XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXrXX X XXXX",
        "X       bpo       X",
        "XXXX X XXXXX X XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXXXX X XXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X  X     P     X  X",
        "XX X X XXXXX X X XX",
        "X    X   X   X    X",
        "X XXXXXX X XXXXXX X",
        "X                 X",
        "XXXXXXXXXXXXXXXXXXX"
    };

    public PacMan() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        loadImages();
        loadMap();

        gameLoop = new Timer(50, this);
        gameLoop.start();
    }

    /* ===== Load Images ===== */
    private void loadImages() {
        wallImage = new ImageIcon(getClass().getResource("./images/wall.png")).getImage();
        pacmanUp = new ImageIcon(getClass().getResource("./images/pacmanUp.png")).getImage();
        pacmanDown = new ImageIcon(getClass().getResource("./images/pacmanDown.png")).getImage();
        pacmanLeft = new ImageIcon(getClass().getResource("./images/pacmanLeft.png")).getImage();
        pacmanRight = new ImageIcon(getClass().getResource("./images/pacmanRight.png")).getImage();

        blueGhost = new ImageIcon(getClass().getResource("./images/blueGhost.png")).getImage();
        orangeGhost = new ImageIcon(getClass().getResource("./images/orangeGhost.png")).getImage();
        pinkGhost = new ImageIcon(getClass().getResource("./images/pinkGhost.png")).getImage();
        redGhost = new ImageIcon(getClass().getResource("./images/redGhost.png")).getImage();
    }

    /* ===== Build Map ===== */
    private void loadMap() {
        walls.clear();
        foods.clear();
        ghosts.clear();

        for (int r = 0; r < rowCount; r++) {
            for (int c = 0; c < columnCount; c++) {
                char tile = tileMap[r].charAt(c);
                int x = c * tileSize;
                int y = r * tileSize;

                switch (tile) {
                    case 'X' -> walls.add(new Block(wallImage, x, y, tileSize, tileSize));
                    case 'P' -> pacman = new Player(pacmanRight, x, y, tileSize, tileSize);
                    case 'b' -> ghosts.add(new Ghost(blueGhost, x, y, tileSize, tileSize));
                    case 'o' -> ghosts.add(new Ghost(orangeGhost, x, y, tileSize, tileSize));
                    case 'p' -> ghosts.add(new Ghost(pinkGhost, x, y, tileSize, tileSize));
                    case 'r' -> ghosts.add(new Ghost(redGhost, x, y, tileSize, tileSize));
                    case ' ' -> foods.add(new Block(null, x + 14, y + 14, 4, 4));
                }
            }
        }
    }

    /* ===== Game Loop ===== */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            pacman.x += pacman.velocityX;
            pacman.y += pacman.velocityY;

            for (Ghost ghost : ghosts)
                ghost.move(walls);
        }
        repaint();
    }

    /* ===== Rendering ===== */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawImage(pacman.image, pacman.x, pacman.y, pacman.width, pacman.height, null);

        for (Ghost ghost : ghosts)
            g.drawImage(ghost.image, ghost.x, ghost.y, ghost.width, ghost.height, null);

        for (Block wall : walls)
            g.drawImage(wall.image, wall.x, wall.y, wall.width, wall.height, null);

        g.setColor(Color.WHITE);
        for (Block food : foods)
            g.fillRect(food.x, food.y, food.width, food.height);
    }

    /* ===== Collision ===== */
    public static boolean collision(Block a, Block b) {
        return a.x < b.x + b.width &&
               a.x + a.width > b.x &&
               a.y < b.y + b.height &&
               a.y + a.height > b.y;
    }

    /* ===== Input ===== */
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyPressed(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            pacman.updateDirection('U', walls);
            pacman.image = pacmanUp;
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            pacman.updateDirection('D', walls);
            pacman.image = pacmanDown;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            pacman.updateDirection('L', walls);
            pacman.image = pacmanLeft;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            pacman.updateDirection('R', walls);
            pacman.image = pacmanRight;
        }
    }
}
