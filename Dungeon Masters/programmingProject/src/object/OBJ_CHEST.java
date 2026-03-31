package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_CHEST extends Entity{

	
	public OBJ_CHEST(GamePanel gp) {
		super(gp);
		
		type = type_consumable;
		name = "Chest";
		down1 = setup("/objects/chest",gp.tileSize, gp.tileSize);
		description = "[" + name + "]\nDude what do you \nneed this for?.";
		

	}
	
}



