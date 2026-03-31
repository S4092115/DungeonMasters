package object;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_Shield_Wood extends Entity{

	public OBJ_Shield_Wood(GamePanel gp) {
		super(gp);
	
		type = type_shield;
		name = "Wood Shield";
		down1 = setup("/objects/shield",gp.tileSize, gp.tileSize);
		defenseValue = 1;
		description = "[" + name + "]\nA beat up shield.";
	
	}

}
