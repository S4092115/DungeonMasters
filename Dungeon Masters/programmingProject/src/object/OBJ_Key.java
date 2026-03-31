package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_Key extends Entity{

	
	public OBJ_Key(GamePanel gp) {
		super(gp);
		
		type = type_consumable;
		name = "Key";
		down1 = setup("/objects/BKEY",gp.tileSize, gp.tileSize);
		description = "[" + name + "]\nOH SHINY.";

	}
	
}
