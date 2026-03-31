package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Entity;
import programmingProject.GamePanel;

public class OBJ_Boots extends Entity {

		
		public OBJ_Boots(GamePanel gp) {
			super(gp);
			
			type = type_pickupOnly;
			name = "Boots";
			down1 = setup("/objects/Bshoes",gp.tileSize, gp.tileSize);
			description = "[" + name + "]\nThey'll never catch you now.";
			
		
		}	
	
	}	