package object;

import main.GamePanel;
import entity.Entity;

public class OBJ_HEARTH extends Entity {


    public OBJ_HEARTH(GamePanel gp) {
        super(gp);
        
        name = "Heart";
        image = setup("/objects/heart_full", gp.tileSize);
        image2 = setup("/objects/heart_half", gp.tileSize);
        image3 = setup("/objects/heart_blank", gp.tileSize);
       
    }

}
