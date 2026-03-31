package monster;

import java.util.Random;

import entity.Entity;
import object.OBJ_Coin;
import object.OBJ_Heart;
import object.OBJ_Potion;
import programmingProject.GamePanel;

public class MON_Ghand extends Entity {

	GamePanel gp;

	
	public MON_Ghand(GamePanel gp) {
		super(gp);
		
		this.gp = gp;

			type = type_monster;
			name = "Slime";
			speed = 1;
			maxLife = 6;
			life = maxLife;
			attack = 4;
			defense = 0;
			exp = 3;
			
			//GHand's solid model
			solidArea.x = 3;
			solidArea.y = 18;
			solidArea.width = 42;
			solidArea.height = 30;
			solidAreaDefaultX = solidArea.x;
			solidAreaDefaultY = solidArea.y;
		
			getImage();
		}
		public void getImage() {
			
			
			
			up1 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
			up2 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
			down1 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
			down2 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
			left1 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
			left2 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
			right1 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
			right2 = setup("/monster/pxArt_1",gp.tileSize, gp.tileSize);
		
		}
	   public void setAction() {
			   
				actionLockCounter ++;
				
				if(actionLockCounter == 180) {
					
					Random random = new Random();
					int i = random.nextInt(100)+1; //pick a random number 1-100
					
					if(i <= 25) {
						direction = "up";
					}
					if(i > 25 && i <= 50) {
						direction = "down";
					}
					if(i > 50 && i <= 75) {
						direction = "left";
					}
					if(i > 75 && i <= 100) {
						direction = "right";
					}
					
					actionLockCounter = 0;
				}
		   }
	   public void damageReaction() {
			  
			  actionLockCounter = 0;
			  direction = gp.player.direction;
	   }
		public void checkDrop() {
			
			//Randomizer
			int i = new Random().nextInt(100)+1;
			
			//Set monster drops
			if(i < 65) {
				dropItem(new OBJ_Coin(gp));
				if(i >= 65 && i < 90) {
					dropItem(new OBJ_Heart(gp)) ;
					if(i >= 90 && i < 100) {
						dropItem(new OBJ_Potion(gp));
				}
			}
			
		}
		}
		}
