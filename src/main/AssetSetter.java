package main;

import entity.NPC_OldMan;
import monster.MON_GreenSlime;
import monster.MON_Orc;
import object.OBJ_Chest;
import object.OBJ_Door;
import object.OBJ_Heart;
import object.OBJ_Key;

public class AssetSetter {
    
    GamePanel gp;

    public AssetSetter(GamePanel gp) {
        this.gp = gp;
    }

    public void setObject() {
        gp.obj[0] = new OBJ_Chest(gp);
        gp.obj[0].worldX = gp.tileSize*10;
        gp.obj[0].worldY = gp.tileSize*8;
        
        gp.obj[1] = new OBJ_Door(gp);
        gp.obj[1].worldX = gp.tileSize*10;
        gp.obj[1].worldY = gp.tileSize*12;
        
        gp.obj[2] = new OBJ_Door(gp);
        gp.obj[2].worldX = gp.tileSize*12;
        gp.obj[2].worldY = gp.tileSize*23;
        
        gp.obj[3] = new OBJ_Heart(gp);
        gp.obj[3].worldX = gp.tileSize*38;
        gp.obj[3].worldY = gp.tileSize*9;


    }

    public void setNPC() {

        gp.npc[0] = new NPC_OldMan(gp);
        gp.npc[0].worldX = gp.tileSize*21;
        gp.npc[0].worldY = gp.tileSize*21;

     }

     public void setMonster() {

        gp.monster[0] = new MON_GreenSlime(gp);
        gp.monster[0].worldX = gp.tileSize*23;
        gp.monster[0].worldY = gp.tileSize*36;

        gp.monster[1] = new MON_GreenSlime(gp);
        gp.monster[1].worldX = gp.tileSize*23;
        gp.monster[1].worldY = gp.tileSize*37;

        gp.monster[2] = new MON_GreenSlime(gp);
        gp.monster[2].worldX = gp.tileSize*22;
        gp.monster[2].worldY = gp.tileSize*36;

        gp.monster[3] = new MON_GreenSlime(gp);
        gp.monster[3].worldX = gp.tileSize*25;
        gp.monster[3].worldY = gp.tileSize*38;

        gp.monster[4] = new MON_GreenSlime(gp);
        gp.monster[4].worldX = gp.tileSize*25;
        gp.monster[4].worldY = gp.tileSize*36;

        gp.monster[6] = new MON_Orc(gp);
        gp.monster[6].worldX = gp.tileSize*24;
        gp.monster[6].worldY = gp.tileSize*37;

        gp.monster[7] = new MON_Orc(gp);
        gp.monster[7].worldX = gp.tileSize*12;
        gp.monster[7].worldY = gp.tileSize*28;

        gp.monster[8] = new MON_Orc(gp);
        gp.monster[8].worldX = gp.tileSize*10;
        gp.monster[8].worldY = gp.tileSize*9;
     }
}
