package object;

import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Entity;
import programmingProject.GamePanel;

	public class OBJ_Heart extends Entity{ //Anytime I want an object on the map copy this code to its own class then go assetsetter

		GamePanel gp;
		
		public OBJ_Heart (GamePanel gp) {
			
			super(gp);
			
			type = type_pickupOnly;
			name = "Heart";
			value = 2;
			down1 = setup("/objects/heart_full",gp.tileSize, gp.tileSize);
			image = setup("/objects/heart_full",gp.tileSize, gp.tileSize);
			image2 = setup("/objects/heart_half",gp.tileSize, gp.tileSize);
			image3 = setup("/objects/heart_empty",gp.tileSize, gp.tileSize);
			
		}
		public void use(Entity entity) {
			
			gp.playSE(10);
			gp.ui.addMessage("Life +" + value);
			entity.life += value;
		}
	}

