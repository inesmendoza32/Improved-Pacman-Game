import java.awt.Image;

public class Block {

    public int x, y, width, height;
    public int startX, startY;
    public int velocityX, velocityY;
    public char direction = 'U';
    public Image image;

    public Block(Image image, int x, int y, int width, int height) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.startX = x;
        this.startY = y;
    }

    // Reset to starting position
    public void reset() {
        x = startX;
        y = startY;
        velocityX = 0;
        velocityY = 0;
    }
}
