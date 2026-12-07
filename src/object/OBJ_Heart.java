package object;


import entity.Entity;
import main.GamePanel;

public class OBJ_Heart extends Entity {
    
   
    
    public OBJ_Heart(GamePanel gp) {
  super(gp);
        name = "Heart";
image=setup("/objects/heart_full",gp.tileSize,gp.tileSize);
image2=setup("/objects/heart_half",gp.tileSize,gp.tileSize);
image3=setup("/objects/heart_blank",gp.tileSize,gp.tileSize);
down1 = setup("/objects/heart_full",gp.tileSize,gp.tileSize);

        collision = true;
        solidArea.x=0;
        solidArea.y=16;
        solidArea.width=48;
        solidArea.height=32;
        solidAreaDefaultX=solidArea.x;
        solidAreaDefaultY=solidArea.y;
    }
}
