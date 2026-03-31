package entity;

import java.util.Random;

import programmingProject.GamePanel;

public class NPC extends Entity{

	
	
	public NPC(GamePanel gp) {
		super(gp);
		
		direction = "down";
		speed = 0;
		
		getImage();
		setDialogue();
	}
	
	public void getImage() {

		up1 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
		up2 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
		down1 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
		down2 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
		left1 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
		left2 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
		right1 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
		right2 = setup("/npc/miku_idle",gp.tileSize, gp.tileSize);
						
	}

	public void setDialogue(){
		dialogues[0]  = "Hello traveller appears you've found \nyourself in this lovely dungeon along \nwith myself"; //use \n to make breaks in text to fit it all into 1 box
		dialogues[1]  = "This place is crawling with all \nkinds of googlies";
		dialogues[2]  = "Hope you have what it takes to \nprotect yourself";
		dialogues[3]  = "By the way if you press enter to my \nright theres a little secret im sure \nyou'll find it but keep it to yourself \nI don't need Tommy and Jarred \npatching it";
		dialogues[4]  = "Good luck \nIll catch up to you a little later";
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
	public void speak(){	

		//Does this characters speacific dialogue whilst also allowing for a method to use for multiple NPCs
		
		super.speak();


	}
}
