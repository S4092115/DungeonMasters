package object;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_Sword_Normal extends Entity{

	public OBJ_Sword_Normal(GamePanel gp) {
		super(gp);
	
	type = type_sword;
	name = "Normal Sword";
	down1 = setup("/objects/sword",gp.tileSize, gp.tileSize);
	attackValue = 2;
	attackArea.width = 20;
	attackArea.height = 20;
	description = "[" + name + "]\nAn old sword.";
	
	}

}
