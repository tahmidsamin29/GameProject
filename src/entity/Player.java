
package entity;

import java.awt.AlphaComposite;
// import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import main.GamePanel; 
import main.KeyHandler;

public class Player extends Entity{

    KeyHandler keyH;

    public final int screenX;
    public final int screenY;
    // public int hasKey = 0;

    public Player(GamePanel gp, KeyHandler keyH){

        super(gp);
        
        this.keyH = keyH;

        screenX = gp.screenWidth/2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        solidArea = new Rectangle(8, 16, 32, 32);
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        attackArea.width=36;
        attackArea.height=36;
        motion1_duration = 5;
        motion2_duration = 25;

        setDefaultValues();
        getPlayerImage();
        getPlayerAttackImage();
    }

    public void setDefaultValues (){
        worldX = gp.tileSize * 23;
        worldY = gp.tileSize * 21;
        speed = 4;
        direction = "down";

        maxLife = 2;
        life = maxLife;
    }

    public void getPlayerImage(){

    up1 = setup("/player/boy_up_1",gp.tileSize,gp.tileSize);
    up2 = setup("/player/boy_up_2",gp.tileSize,gp.tileSize);
    down1 = setup("/player/boy_down_1",gp.tileSize,gp.tileSize);
    down2 = setup("/player/boy_down_2",gp.tileSize,gp.tileSize);
    left1 = setup("/player/boy_left_1",gp.tileSize,gp.tileSize);
    left2 = setup("/player/boy_left_2",gp.tileSize,gp.tileSize);
    right1 = setup("/player/boy_right_1",gp.tileSize,gp.tileSize);
    right2 = setup("/player/boy_right_2",gp.tileSize,gp.tileSize);

    }

public void getPlayerAttackImage(){
    attackUp1=setup("/player/boy_attack_up_1",gp.tileSize,gp.tileSize*2);
    attackUp2=setup("/player/boy_attack_up_2",gp.tileSize,gp.tileSize*2);
    attackDown1=setup("/player/boy_attack_down_1",gp.tileSize,gp.tileSize*2);
    attackDown2=setup("/player/boy_attack_down_2",gp.tileSize,gp.tileSize*2);
    attackLeft1=setup("/player/boy_attack_left_1",gp.tileSize*2,gp.tileSize);
    attackLeft2=setup("/player/boy_attack_left_2",gp.tileSize*2,gp.tileSize);
    attackRight1=setup("/player/boy_attack_right_1",gp.tileSize*2,gp.tileSize);
    attackRight2=setup("/player/boy_attack_right_2",gp.tileSize*2,gp.tileSize);


}

    public void update(){
        if(attacking==true){
            attacking();
        }
       else if(keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true||keyH.enterPressed==true){
            if(keyH.upPressed == true){
            direction = "up";
            
        }
        else if(keyH.downPressed == true){
            direction = "down";
            
        }
        else if(keyH.leftPressed == true){
            direction = "left";
            
        }
        else if(keyH.rightPressed == true){
            direction = "right";
            
        }

        collisionOn = false;
        gp.cChecker.checkTile(this);

        int objIndex = gp.cChecker.checkObject(this, true);
        pickUpObject(objIndex);

        int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
        interactNPC(npcIndex);
        // System.out.println("x=" + worldX + " y=" + worldY + " dir=" + direction + " state=" + gp.gameState);
        gp.eHandler.checkEvent();

        int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
        contactMonster(monsterIndex);

        if(collisionOn == false&keyH.enterPressed==false) {
            switch(direction) {
                case "up":
                    worldY = worldY - speed;
                    break;
                case "down":
                    worldY = worldY + speed;
                    break;
                case "left":
                    worldX = worldX - speed;
                    break;
                case "right":
                    worldX = worldX + speed;
                    break;
            }
        }
gp.keyH.enterPressed=false;
        spriteCounter++;
        if(spriteCounter > 10){
            if(spriteNum == 1){
                spriteNum = 2;
            }
            else if(spriteNum == 2){
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
        }

        if(invincible == true) {
            invincibleCounter++;
            if(invincibleCounter > 60) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
        if (life <= 0) {
            gp.gameState = gp.gameOverState;
            gp.ui.commandNum = 0;
            gp.stopMusic();
            gp.playSE(12);
        }
    }
public void attacking(){
    spriteCounter++;
    if(spriteCounter<=5){
        spriteNum=1;
    }
    if(spriteCounter>5&&spriteCounter<=25){
        spriteNum=2;
        int currentWorldX=worldX;
        int currentWorldY=worldY;
        int solidAreaWidth=solidArea.width;
        int solidAreaHeight=solidArea.height;
        switch (direction) {
                case "up":
                worldY-=attackArea.height;break;
                case "down": worldY+=attackArea.width;break;
                 case "left": worldX-=attackArea.height;break;
                case "right": worldX+=attackArea.width;break;
       
        }
        solidArea.width=attackArea.width;
        solidArea.height=attackArea.width;
        int monsterIndex=gp.cChecker.checkEntity(this,gp.monster);
        worldX=currentWorldX;
        worldY=currentWorldY;
        solidArea.width=solidAreaWidth;
        solidArea.height=solidAreaHeight;
        damageMonster(monsterIndex);
    }
    if(spriteCounter>25){
        spriteNum=1;
        spriteCounter=0;
        attacking=false;
    }
}
    public void pickUpObject(int i) {
        if(i != 999) {
            if(gp.obj[i].name == "Chest")
            gp.gameState = gp.gameFinishedState;
            if(gp.obj[i].name == "Heart")
            maxLife = 10;
            life = maxLife;
            gp.obj[i] = null;
            

    }}

    public void interactNPC(int i) {
        if(i != 999) {
        if(gp.keyH.enterPressed == true) {
        gp.gameState = gp.dialogueState;
        gp.npc[i].speak();}
    
    }
    else{

        if(gp.keyH.enterPressed==true){
            gp.playSE(5);
            attacking=true;
        }
    }
    gp.keyH.enterPressed = false;
    }

    public void contactMonster(int i) {
        if(i != 999) {

            if(invincible == false && gp.monster[i].dying == false){
            gp.playSE(7);
            life -= 1;
            invincible = true;
        }}
    }
public void damageMonster(int i){
    if(i!=999){
        
       if(gp.monster[i].invincible==false){
        gp.playSE(6);
        gp.monster[i].life-=1;
        gp.monster[i].invincible=true;
        gp.monster[i].damageReaction();
        if(gp.monster[i].life<=0){
            gp.monster[i].dying = true;
        }
       }
       
  
}
}
    public void draw(Graphics2D g2) {
        // g2.setColor(Color.white);
        // g2.fillRect(x, y, gp.tileSize, gp.tileSize);

        BufferedImage image = null;
int tempScreenX=screenX;
int tempScreenY=screenY;

        switch(direction){
            case "up":
                if(attacking==false){
                   if(spriteNum==1) image = up1;
                  if(spriteNum==2)   image = up2;
                }
               if(attacking==true){
                tempScreenY=screenY-gp.tileSize;
                   if(spriteNum==1)  image=attackUp1; 
                  if(spriteNum==2)  image=attackUp2;
                }
                break;
            case "down":
                  if(attacking==false){
                if(spriteNum==1)     image = down1;
                   if(spriteNum==2) image = down2;
                }
               if(attacking==true){
               if(spriteNum==1)      image=attackDown1;
                  if(spriteNum==2)  image=attackDown2;
                }
                break;
            case "left":
                  if(attacking==false){
              if(spriteNum==1)       image = left1;
                  if(spriteNum==2)  image = left2;
                }
               if(attacking==true){
                tempScreenX=screenX-gp.tileSize;
                 if(spriteNum==1)    image=attackLeft1;
                  if(spriteNum==2)  image=attackLeft2;
                }
                break;
            case "right":
                  if(attacking==false){
                    if(spriteNum==1)    image = right1;
                 if(spriteNum==2)   image = right2;
                }
               if(attacking==true){
                if(spriteNum==1)    image=attackRight1;
                 if(spriteNum==2)   image=attackRight2;
                }
                break;
        }

        if(invincible == true) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
        }
        g2.drawImage(image, tempScreenX, tempScreenY, null);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }

    public void restoreLife() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'restoreLife'");
    }

    

}