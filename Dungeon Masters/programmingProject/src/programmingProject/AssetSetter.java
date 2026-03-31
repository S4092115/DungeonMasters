package programmingProject;

import entity.NPC;
import monster.MON_Ghand;
import monster.MON_Slime;
import object.OBJ_Boots;
import object.OBJ_CHEST;
import object.OBJ_Key;
import object.OBJ_Longsword;
import object.OBJ_Potion;

public class AssetSetter {

	
	GamePanel gp;
	
	public AssetSetter(GamePanel gp) {
		this.gp = gp;
	}
public void setObject() { //Add objects here Y = up and down X = left and right
	
	gp.obj[0] = new OBJ_Key(gp);
	gp.obj[0].worldX = 39 * gp.tileSize;
	gp.obj[0].worldY = 22 * gp.tileSize;
	
	gp.obj[1] = new OBJ_Key(gp);
	gp.obj[1].worldX = 14 * gp.tileSize;
	gp.obj[1].worldY = 5 * gp.tileSize;
	
	gp.obj[2] = new OBJ_Key(gp);
	gp.obj[2].worldX = 10 * gp.tileSize;
	gp.obj[2].worldY = 48 * gp.tileSize;
	
	gp.obj[3] = new OBJ_CHEST(gp);
	gp.obj[3].worldX = 10 * gp.tileSize;
	gp.obj[3].worldY = 10 * gp.tileSize;
	
	gp.obj[4] = new OBJ_Potion(gp);
	gp.obj[4].worldX = 44 * gp.tileSize;
	gp.obj[4].worldY = 42 * gp.tileSize;
	
	gp.obj[4] = new OBJ_Boots(gp);
	gp.obj[4].worldX = 48 * gp.tileSize;
	gp.obj[4].worldY = 1 * gp.tileSize;
	
	gp.obj[5] = new OBJ_Potion(gp);
	gp.obj[5].worldX = 44 * gp.tileSize;
	gp.obj[5].worldY = 42 * gp.tileSize;
	
	gp.obj[6] = new OBJ_Longsword(gp);
	gp.obj[6].worldX = 10 * gp.tileSize;
	gp.obj[6].worldY = 10 * gp.tileSize;
	
	gp.obj[7] = new OBJ_Potion(gp);
	gp.obj[7].worldX = 10 * gp.tileSize;
	gp.obj[7].worldY = 44 * gp.tileSize;
	}


public void setNPC() {
	
	gp.npc[0] = new NPC(gp);
	gp.npc[0].worldX = gp.tileSize*25;
	gp.npc[0].worldY = gp.tileSize*27;
}

public void setMonster() {
	
	gp.monster[0] = new MON_Slime(gp);
	gp.monster[0].worldX = gp.tileSize*13;
    gp.monster[0].worldY = gp.tileSize*4;
    
	gp.monster[1] = new MON_Ghand(gp);
	gp.monster[1].worldX = gp.tileSize*46;
    gp.monster[1].worldY = gp.tileSize*44;
    
	gp.monster[2] = new MON_Slime(gp);
	gp.monster[2].worldX = gp.tileSize*15;
    gp.monster[2].worldY = gp.tileSize*28;
}




}
