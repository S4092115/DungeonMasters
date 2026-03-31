package object;

import java.awt.Font;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_Longsword extends Entity{

	public OBJ_Longsword(GamePanel gp) {
		super(gp);
		
		type = type_longsword;
		name = "Longsword";
		down1 = setup("/objects/longsword",gp.tileSize, gp.tileSize);
		attackValue = 1;
		attackArea.width = 45;
		attackArea.height = 45;
		description = "[" + name + "]\nReaches further but \nat what cost?";
		

	}
	

}
