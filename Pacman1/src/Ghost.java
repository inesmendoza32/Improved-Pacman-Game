import java.awt.Image;
import java.util.Random;
import java.util.Set;

public class Ghost extends Block {

    private static final char[] DIRECTIONS = {'U', 'D', 'L', 'R'};
    private static final Random random = new Random();
    
    // Minimum steps required between random direction changes
    private static final int DECISION_COOLDOWN_STEPS = 5; 
    private int stepsSinceLastTurn = 0;
    
    private final int speed;

    public Ghost(Image image, int x, int y, int size, int tileSize) {
        super(image, x, y, size, size); 
        this.speed = tileSize / 4;
        updateDirection(randomDirection());
    }

    // Move ghost and handle direction change logic
    public void move(Set<Block> walls) {
        
        stepsSinceLastTurn++;
        
        x += velocityX;
        y += velocityY;
        
        Block hitWall = checkCollision(walls);
        
        if (hitWall != null) {
            // Revert movement and force a turn
            x -= velocityX;
            y -= velocityY;
            
            char newDir = findValidDirection(walls);
            updateDirection(newDir);
            stepsSinceLastTurn = 0; // Reset cooldown
            
        } else {
            // Check for random turn only at intersections and when cooldown is over
            if (isCentered() && stepsSinceLastTurn >= DECISION_COOLDOWN_STEPS) {
                
                // 30% chance to check for a new direction
                if (random.nextInt(100) < 30) { 
                    
                    char newDir = findValidDirection(walls);
                    
                    if (newDir != direction) {
                        updateDirection(newDir);
                        stepsSinceLastTurn = 0; // Reset cooldown
                    }
                }
            }
        }
    }
    
    // Check if the ghost is centered on a grid tile
    private boolean isCentered() {
        return x % speed == 0 && y % speed == 0;
    }

    // Find a random direction that does not hit a wall immediately
    private char findValidDirection(Set<Block> walls) {
        
        char[] possibleDirections = DIRECTIONS.clone();
        
        // Prioritize directions that are not the reverse of current
        for (char testDir : possibleDirections) {
            if (testDir != reverseDirection() && canMoveToDirection(testDir, walls)) {
                return testDir;
            }
        }
        
        // Fallback: Check the reverse direction
        if (canMoveToDirection(reverseDirection(), walls)) {
             return reverseDirection();
        }
        
        return direction;
    }
    
    // Check if moving one step in testDir results in a collision
    private boolean canMoveToDirection(char testDir, Set<Block> walls) {
        int testX = x;
        int testY = y;
        
        // Calculate hypothetical position
        if (testDir == 'U') testY -= speed;
        if (testDir == 'D') testY += speed;
        if (testDir == 'L') testX -= speed;
        if (testDir == 'R') testX += speed;

        // Use a temporary block for collision check
        Block tempGhost = new Block(null, testX, testY, width, height); 
        
        for (Block wall : walls) {
            if (PacMan.collision(tempGhost, wall)) {
                return false; 
            }
        }
        return true; 
    }
    
    // Check for collision and return the wall block if found
    private Block checkCollision(Set<Block> walls) {
        for (Block wall : walls) {
            if (PacMan.collision(this, wall)) {
                return wall;
            }
        }
        return null;
    }
    
    // Get the opposite of the current direction
    private char reverseDirection() {
        if (direction == 'U') return 'D';
        if (direction == 'D') return 'U';
        if (direction == 'L') return 'R';
        if (direction == 'R') return 'L';
        return direction;
    }

    // Set new direction and update velocities
    private void updateDirection(char newDirection) {
        direction = newDirection;
        velocityX = 0;
        velocityY = 0;

        if (direction == 'U') velocityY = -speed;
        if (direction == 'D') velocityY =  speed;
        if (direction == 'L') velocityX = -speed;
        if (direction == 'R') velocityX =  speed;
    }

    // Return a random direction from the array
    private char randomDirection() {
        return DIRECTIONS[random.nextInt(4)];
    }
}