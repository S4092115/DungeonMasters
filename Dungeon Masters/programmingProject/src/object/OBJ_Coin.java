package object;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_Coin extends Entity{

	GamePanel gp;
	int value = 5;
	
	public OBJ_Coin(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = type_consumable;
		name = "Coin";
		value = 1;
		down1 = setup("/objects/coin",gp.tileSize, gp.tileSize);
		description = "[" + name + "]\nI'm RICH!.";

	}
public void use(Entity entity) {
	
	   gp.playSE(10);
	   gp.ui.addMessage("Coin +" + value);
	   gp.player.coin += value;
		

	
}
}

	

