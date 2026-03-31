package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_Potion extends Entity{

	GamePanel gp;
	
	public OBJ_Potion(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = type_consumable;
		name = "Potion";
		value = 5;
		down1 = setup("/objects/BHPpotion",gp.tileSize, gp.tileSize);
		description = "[" + name + "]\nGotta stay healthy.";

	}
	public void use(Entity entity) {
		
		gp.gameState = gp.dialogueState;
		gp.ui.currentDialogue = "You drink the " + name + "!\n"
				+ "Your life has been restored by " + value + ".";
		entity.life += value;
		gp.playSE(7);
	}
	
}
