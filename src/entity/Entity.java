package entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UtilityTool;

public class Entity {

    GamePanel gp;
    public int worldX, worldY;
    public int speed;
    public int defaultSpeed;

    public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
    public BufferedImage attackUp1,attackUp2,attackDown1,attackDown2,attackLeft1,attackLeft2,attackRight1,attackRight2,guardUp,guardDown,guardLeft,guardRight;

    public String direction="down";
    public boolean guarding=false;
    public int spriteCounter = 0;
    public int spriteNum = 1;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public Rectangle attackArea=new Rectangle(0,0,0,0);
    public int solidAreaDefaultX, solidAreaDefaultY;
    public boolean collisionOn = false;
    public int actionLockCounter = 0;
    
    public int maxLife;
    public int life;
    public boolean invincible = false;
    public boolean attacking=false;
    public int attack;
    public int motion1_duration;
    public int motion2_duration;
    public int invincibleCounter = 0;
    public int dyingCounter = 0;
    int hpBarCounter = 0;
    public int kills;

    public int type;
    public int type_monster = 2;
    public boolean alive = true;
    public boolean dying = false;
    boolean hpBarOn = false;

    public String[] dialogues = new String[20];
    int dialogueIndex = 0; 
    public BufferedImage image, image2, image3;
    public String name;
    public boolean collision = false;
    public Entity(GamePanel gp){
        this.gp = gp;
    }

    public void setAction(){

    }

    public void damageReaction() {

    }

    public int getXDistance(Entity target) {
        int result = (int) (worldX - gp.player.worldX);
        if(result < 0) {
            result*=-1;
        }

        return result;
    }

    public int getYDistance(Entity target) {
        int result = (int) (worldY - gp.player.worldY);
        if(result < 0) {
            result*=-1;
        }

        return result;
    }


    public void getRandomDirection(int interval) {
        
        actionLockCounter++;

        if(actionLockCounter > interval) {
        Random random = new Random();
        int i = random.nextInt(100)+1;

        if(i <= 25){direction = "up";}
        if(i > 25 && i <= 50) {direction = "down";}
        if(i >50 && i <= 75) {direction = "right";}
        if(i > 75 && i <= 100) {direction = "left";}

        actionLockCounter = 0;

        
        }
    }

    public void moveTowardsPlayer(int interval) {

        actionLockCounter++;

        if(actionLockCounter > interval) {
            if(getXDistance(gp.player) > getYDistance(gp.player)){
                if(gp.player.worldX > worldX) {
                    direction = "right";
                }
                else{
                    direction = "left";
                }
            }
            else if(getXDistance(gp.player) < getYDistance(gp.player)){
                if(gp.player.worldY > worldY) {
                    direction = "down";
                }
                else{
                    direction = "up";
                }
            }
        actionLockCounter = 0;
        }


    }

    public void damagePlayer(int attack) {
        if(gp.player.invincible==false){
        gp.playSE(7);
        gp.player.life -= attack;
        gp.player.invincible=true;
        // if(gp.monster[i].life<=0){
        //     gp.monster[i].dying = true;
        // }
       }
    }

    public void checkAttackOrNot(int rate, int straight, int horizontal) {
        
        boolean targetInRange = false;
        int xDis = getXDistance(gp.player);
        int yDis = getYDistance(gp.player);

        switch(direction) {
        case "up" : if(gp.player.worldY < worldY && yDis <= straight && xDis <= gp.tileSize / 2) { targetInRange = true; } break;
        case "down" : if(gp.player.worldY > worldY && yDis <= straight && xDis <= gp.tileSize / 2) { targetInRange = true; } break;
        case "left" : if(gp.player.worldX < worldX && xDis <= horizontal && yDis <= gp.tileSize / 2) { targetInRange = true; } break;
        case "right" : if(gp.player.worldX > worldX && xDis <= horizontal && yDis <= gp.tileSize / 2) { targetInRange = true; } break; }
    
        if(targetInRange == true) {

            int i = new Random().nextInt(rate);
            if(i == 0) {
            attacking = true;
            spriteNum = 1;
            spriteCounter = 0;}
        }
    }
    

    public void attacking(){
    spriteCounter++;
    if(spriteCounter<=motion1_duration){
        spriteNum=1;
    }
    if(spriteCounter>motion1_duration &&spriteCounter<=motion2_duration){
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

        if(type == type_monster){
            if(gp.cChecker.checkPlayer(this) == true){
                damagePlayer(attack);
            }
        }
        else{
            gp.player.damageMonster(monsterIndex);
        }

        worldX=currentWorldX;
        worldY=currentWorldY;
        solidArea.width=solidAreaWidth;
        solidArea.height=solidAreaHeight;

    }
    if(spriteCounter>motion2_duration){
        spriteNum=1;
        spriteCounter=0;
        attacking=false;
    }
}

    public void speak(){

        if(dialogues[dialogueIndex] == null) {
            dialogueIndex = 0;
        } 
        gp.ui.currentDialogue = dialogues[dialogueIndex];
        dialogueIndex++;

        switch(gp.player.direction) {
            case "up":
                direction = "down";
                break;
            case "down":
                direction = "up";
                break;
            case "left":
                direction = "right";
                break;
            case "right":
                direction = "left";
                break;
        }
    }

    public void update(){

        if(attacking == true) {
            attacking();
        }

        else{ 

        collisionOn = false;
        gp.cChecker.checkTile(this);
        gp.cChecker.checkObject(this, false);
        boolean contactPlayer = gp.cChecker.checkPlayer(this);
        gp.cChecker.checkEntity(this, gp.npc);
        gp.cChecker.checkEntity(this, gp.monster);

        if(this.type == type_monster && contactPlayer == true && this.name == "Green Slime") {
            if(gp.player.invincible == false) {
                gp.playSE(7);
                gp.player.life -= 1;
                gp.player.invincible = true;
            }
        }

        setAction();
        
        if(collisionOn == false) {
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

        spriteCounter++;
        if(spriteCounter > 24){
            if(spriteNum == 1){
                spriteNum = 2;
            }
            else if(spriteNum == 2){
                spriteNum = 1;
            }
            spriteCounter = 0;
        }}
              if(invincible == true) {
            invincibleCounter++;
            if(invincibleCounter > 20) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
    }

    public void draw(Graphics2D g2) {

        BufferedImage image = null;

        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
        worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
        worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
        worldY - gp.tileSize < gp.player.worldY + gp.player.screenY){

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

        if(type == type_monster && hpBarOn == true) {

            double oneScale = (double)gp.tileSize/maxLife;
            double hpBarValue = oneScale * life;

            g2.setColor(new Color(35,35,35));
            g2.fillRect(screenX - 1 , screenY - 16, gp.tileSize+2, 12);

            g2.setColor(new Color(255,0,30));
            g2.fillRect(screenX, screenY - 15, (int)hpBarValue, 10);

            if(hpBarCounter > 600) {
                hpBarCounter = 0;
                hpBarOn = false;
            }
        }

        if(invincible == true) {

            hpBarOn = true;
            hpBarCounter = 0;
            changeAlpha(g2, 0.4f);
        }
        if(dying == true) {

            dyingAnimation(g2);
        }

        g2.drawImage(image, tempScreenX, tempScreenY , null);
        changeAlpha(g2, 1f);

    }
    }

    public void dyingAnimation(Graphics2D g2) {

        dyingCounter++;
        int i = 5;

        if(dyingCounter <= i) {
            changeAlpha(g2, 0f);
        }
        if(dyingCounter > i && dyingCounter <= i*2) {
            changeAlpha(g2, 1f);
        }
        if(dyingCounter > i*2 && dyingCounter <= i*3) {
            changeAlpha(g2, 0f);
        }
        if(dyingCounter > i*3 && dyingCounter <= i*4) {
            changeAlpha(g2, 1f);
        }
        if(dyingCounter > i*4 && dyingCounter <= i*5) {
            changeAlpha(g2, 0f);
        }
        if(dyingCounter > i*5 && dyingCounter <= i*6) {
            changeAlpha(g2, 1f);
        }
        if(dyingCounter > i*6 && dyingCounter <= i*7) {
            changeAlpha(g2, 0f);
        }
        if(dyingCounter > i*7 && dyingCounter <= i*8) {
            changeAlpha(g2, 1f);
        }
        if(dyingCounter > i*8) {
            alive = false;
            // gp.player.kills++;
            // System.out.println("Kills: "+kills);
        }
    }

    public void changeAlpha(Graphics2D g2, float alphaValue) {
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
    }
    
    public BufferedImage setup(String imagePath,int width,int height) {

        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {

            image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
            image = uTool.scaleImage(image, width, height);


        } catch(IOException e) {
            e.printStackTrace();
        }
        return image;
    }

}
