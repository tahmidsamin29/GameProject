package monster;


import entity.Entity;
import main.GamePanel;

public class MON_Orc extends Entity {
    GamePanel gp;
    public MON_Orc(GamePanel gp) {
        super(gp);
        this.gp = gp;
        name = "Orc";
        speed = 1;
        maxLife = 7;
        life = maxLife;
        type = type_monster;
        defaultSpeed = 1;
        speed = 1;
        attack = 8;
        motion1_duration = 35;
        motion2_duration =60;

        solidArea.x = 4;
        solidArea.y = 4;
        solidArea.width = 40;
        solidArea.height = 44;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        attackArea.width = 48;
        attackArea.height = 48;

        getImage();
        getAttackImage();
    }

    public void getImage() {

        up1 = setup("/monster/orc_up_1",gp.tileSize,gp.tileSize);
        up2 = setup("/monster/orc_up_2",gp.tileSize,gp.tileSize);
        down1 = setup("/monster/orc_down_1",gp.tileSize,gp.tileSize);
        down2 = setup("/monster/orc_down_2",gp.tileSize,gp.tileSize);
        left1 = setup("/monster/orc_left_1",gp.tileSize,gp.tileSize);
        left2 = setup("/monster/orc_left_2",gp.tileSize,gp.tileSize);
        right1 = setup("/monster/orc_right_1",gp.tileSize,gp.tileSize);
        right2 = setup("/monster/orc_right_2",gp.tileSize,gp.tileSize);

    }

    public void getAttackImage() {

    attackUp1=setup("/monster/orc_attack_up_1",gp.tileSize,gp.tileSize*2);
    attackUp2=setup("/monster/orc_attack_up_2",gp.tileSize,gp.tileSize*2);
    attackDown1=setup("/monster/orc_attack_down_1",gp.tileSize,gp.tileSize*2);
    attackDown2=setup("/monster/orc_attack_down_2",gp.tileSize,gp.tileSize*2);
    attackLeft1=setup("/monster/orc_attack_left_1",gp.tileSize*2,gp.tileSize);
    attackLeft2=setup("/monster/orc_attack_left_2",gp.tileSize*2,gp.tileSize);
    attackRight1=setup("/monster/orc_attack_right_1",gp.tileSize*2,gp.tileSize);
    attackRight2=setup("/monster/orc_attack_right_2",gp.tileSize*2,gp.tileSize);
    }

    public void setAction() {

        if(getXDistance(gp.player) < 2*gp.tileSize || getYDistance(gp.player) < 2*gp.tileSize){
            moveTowardsPlayer(60);
        }

        else{

        getRandomDirection(120);}

        if(attacking == false) {
            checkAttackOrNot(30, gp.tileSize*2, gp.tileSize*2);
        }
    }

    public void damageReaction() {

        actionLockCounter = 0;
        String getPlayerDirection = gp.player.direction;
        switch (getPlayerDirection) {
            case "up": direction = "down"; break;
            case "down": direction = "up"; break;
            case "left": direction = "right"; break;
            case "right": direction = "left"; break;

        }
    }
    
}
