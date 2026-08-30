package object;

import entity.Entity;
import javax.imageio.ImageIO;
import main.GamePanel;

public class OBJ_Door extends Entity {

    GamePanel gp;

    public OBJ_Door(GamePanel gp) {
        super(gp);
        name = "Door";
        down1 = setup("/objects/door");
        collision = true; // Set collision to true for the door

        solidArea.x = 0;
        solidArea.y = 16;
        solidArea.width = 48; // Set the width of the solid area for the door
        solidArea.height = 48; // Set the height of the solid area for the door
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }       
}
