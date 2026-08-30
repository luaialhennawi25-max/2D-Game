package entity;

import java.util.Random;
import main.GamePanel;

public class NPC_OldMan extends Entity {

    public NPC_OldMan(GamePanel gp) {
        super(gp);

        direction = "down";
        speed = 1;
        getImage();
        setDialogue();

        
    }

    public void getImage() {

        up1 = setup("/npc/oldman_up_1");
        up2 = setup("/npc/oldman_up_2");
        down1 = setup("/npc/oldman_down_1");
        down2 = setup("/npc/oldman_down_2");
        left1 = setup("/npc/oldman_left_1");
        left2 = setup("/npc/oldman_left_2");
        right1 = setup("/npc/oldman_right_1");
        right2 = setup("/npc/oldman_right_2");
    }

    public void setDialogue() {
        dialogues[0] = "Hello, young man!";
        dialogues[1] = "So you've come to this island to find \nthe treasure?";
        dialogues[2] = "I used to be a great adventurer like you,\nbut then I found a treasure chest and\nit was so heavy that I couldn't carry it.";
        dialogues[3] = "I had to leave it behind and now I'm too \nold to go back and get it.";
        dialogues[4] = "Sorry I couldn't be of more help.";
        dialogues[5] = "Good luck on your adventure!";
    }

    public void setAction() {

        actionLockCounter++;

        if (actionLockCounter == 120) {

        Random random = new Random();
        int i = random.nextInt(100) + 1; // pick up a number from 1 to 100

        if (i <= 25) {
            direction = "up";
        }
        if (i > 25 && i <= 50) {
            direction = "down";
        }
        if (i > 50 && i <= 75) {
            direction = "left";
        }
        if (i > 75 && i <= 100) {
            direction = "right";
        }
        actionLockCounter = 0;
    }

  }
   public void speak() {
        super.speak();
    }


}




