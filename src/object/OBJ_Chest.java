package object;

import javax.imageio.ImageIO;
import main.GamePanel;
import entity.Entity;

public class OBJ_Chest extends Entity {

    GamePanel gp;

    public OBJ_Chest(GamePanel gp) {
        super(gp);
        name = "Chest";
        down1 = setup("/objects/chest");
    }
}
