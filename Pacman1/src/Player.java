import java.awt.Image;
import java.util.Set;

public class Player extends Block {

    private final int speed;

    public Player(Image image, int x, int y, int size, int tileSize) {
        super(image, x, y, size, size);
        this.speed = tileSize / 4;
    }

    // Change direction and prevent wall collision
    public void updateDirection(char newDirection, Set<Block> walls) {
        char prevDirection = direction;
        direction = newDirection;
        updateVelocity();

        x += velocityX;
        y += velocityY;

        for (Block wall : walls) {
            if (PacMan.collision(this, wall)) {
                x -= velocityX;
                y -= velocityY;
                direction = prevDirection;
                updateVelocity();
                break;
            }
        }
    }

    // Set velocity based on direction
    private void updateVelocity() {
        velocityX = 0;
        velocityY = 0;

        if (direction == 'U') velocityY = -speed;
        if (direction == 'D') velocityY =  speed;
        if (direction == 'L') velocityX = -speed;
        if (direction == 'R') velocityX =  speed;
    }
}
