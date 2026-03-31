package entity;


import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import object.OBJ_Key;
import object.OBJ_Shield_Wood;
import object.OBJ_Sword_Normal;
import programmingProject.GamePanel;
import programmingProject.KeyHandler;

public class Player extends Entity {


	KeyHandler keyH;
	public final int screenX;
	public final int screenY;
	public int hasKey = 0;
	public boolean attackCanceled = false;
	public ArrayList<Entity> inventory = new ArrayList<>();
	public final int maxInventorySize = 20;

	
	
	public Player(GamePanel gp, KeyHandler keyH) {
		
		super(gp);
		 
		this.keyH = keyH;
		
		screenX = gp.screenWidth/2 - (gp.tileSize/2);
		screenY = gp.screenHeight/2 - (gp.tileSize/2);
		
		solidArea = new Rectangle(); //determining the actual collision size of the player x, y, width, height
		solidArea.x = 8;
		solidArea.y = 16;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		solidArea.width = 32;
		solidArea.height = 32;
		
		
		setDefaultValues();
		getPlayerImage();
		getPlayerAttackImage();
		setItems();
	}


	public void setDefaultValues() {
		
		worldX = gp.tileSize * 23;
		worldY = gp.tileSize * 21;
		speed = 2;
		direction = "down";
		
		//Player status
		level = 1;
		maxLife = 6;
		life = maxLife;
		strength = 1; //More strength = more damage output
		dexterity = 1; //More dexterity = less incoming damage
		exp = 0;
		nextLevelExp = 5;
		coin = 0;
		currentWeapon = new OBJ_Sword_Normal(gp);
		currentShield = new OBJ_Shield_Wood(gp);
		attack = getAttack(); //Total attack damage is calc by strength and weapon
		defense = getDefense(); //Total defense is calc by dexterity and shield
	}
	public void setItems(){
		
		inventory.clear();
		inventory.add(currentWeapon);
	    inventory.add(currentShield);
	}
	public int getAttack() {
		attackArea = currentWeapon.attackArea;
		return attack = strength*currentWeapon.attackValue;
		
	}
	public int getDefense() {
		return defense = dexterity*currentShield.defenseValue;
	}
	
	public void getPlayerImage() {

		up1 = setup("/player/walkup",gp.tileSize, gp.tileSize);
		up2 = setup("/player/runup",gp.tileSize, gp.tileSize);
		down1 = setup("/player/walkdown",gp.tileSize, gp.tileSize);
		down2 = setup("/player/rundown",gp.tileSize, gp.tileSize);
		left1 = setup("/player/walkleft",gp.tileSize, gp.tileSize);
		left2 = setup("/player/runleft",gp.tileSize, gp.tileSize);
		right1 = setup("/player/walkright",gp.tileSize, gp.tileSize);
		right2 = setup("/player/runright",gp.tileSize, gp.tileSize);
						
	}
	public void getPlayerAttackImage() {
		
		attackUp1 = setup("/player/up_attack",gp.tileSize, gp.tileSize); //If importing different sprites for attscking they go here
		attackUp2 = setup("/player/up_attack",gp.tileSize, gp.tileSize);
		attackDown1 = setup("/player/down_attack",gp.tileSize, gp.tileSize);
		attackDown2 = setup("/player/down_attack",gp.tileSize, gp.tileSize);
		attackLeft1 = setup("/player/left_attack",gp.tileSize, gp.tileSize);
		attackLeft2 = setup("/player/left_attack",gp.tileSize, gp.tileSize);
		attackRight1 = setup("/player/right_attack",gp.tileSize, gp.tileSize);
		attackRight2 = setup("/player/right_attack",gp.tileSize, gp.tileSize);
	
		
	}
	public void update() { //determines what direction the player moves based on what key is pressed
		
		if(attacking == true) {
			attacking();
		}
    	
		else if(keyH.upPressed == true || keyH.downPressed == true ||
				keyH.leftPressed == true || keyH.rightPressed == true || keyH.enterPressed == true) {
		
		if(keyH.upPressed == true) {
    		direction = "up";
    	}
    	else if(keyH.downPressed == true) {
    		direction = "down";
    	}
    	else if(keyH.leftPressed == true) {
    		direction = "left";
    	}
    	else if(keyH.rightPressed == true) {
    		direction = "right";
    	}
    	//Checking tile collision
    	collisionOn = false;
    	gp.cChecker.checkTile(this);
    	
    	// Check object collision
    	int objIndex = gp.cChecker.checkObject(this, true);
    	pickUpObject(objIndex);
    	
    	//Checking NPC collision 
    	int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
    	interactNPC(npcIndex);
    	
    	//Check monster collision
    	int monsterIndex = gp.cChecker.checkEntity(this,  gp.monster);
    	contactMonster(monsterIndex);
    	
    	//Check Event
    	gp.eHandler.checkEvent();
    	
    	//If Collsion is false player is allowed to move
    	if(collisionOn == false && keyH.enterPressed == false) {
    	
    	switch(direction) {
    	case "up": 
    	worldY -= speed; 
    	break;
    	case "down":
    	worldY += speed; 
    	break;
    	case "left":
    	worldX -= speed; 
    	break;
    	case "right": 
    	worldX += speed;
    	break;
    	}
    	
    	}
    	
    	if(keyH.enterPressed == true && attackCanceled == false) {
    		gp.playSE(5);
    		attacking = true;
    		spriteCounter = 0;
    	}
    	
    	attackCanceled = false;
    	
    	gp.keyH.enterPressed = false;
    	
    	spriteCounter++;
    	if(spriteCounter > 12) {
    		if(spriteNum == 1) {
    			spriteNum = 2;
    		}
    		else if(spriteNum ==2) {
    			spriteNum =1;
    			}
    	spriteCounter = 0;
    	}
		}
	
		//Needs to be outside KeyIf statement
		if(invincible == true) {
			invincibleCounter++;
			if(invincibleCounter > 60) {
				invincible = false;
				invincibleCounter = 0;
			}
		}
}
	
	public void attacking() {
		
		spriteCounter++;
		
		if(spriteCounter <=5) {
			spriteNum = 1;
		}
		if(spriteCounter > 5 && spriteCounter <= 25) {
			spriteNum = 2;
			
			//save current worldX and worldY and solidArea
			int currentWorldX = worldX;
			int currentWorldY = worldY;
			int solidAreaWidth = solidArea.width;
			int solidAreaHeight = solidArea.height;
			
			//Adjusting avbove variables
			switch(direction) {
			case "up": worldY -= attackArea.height; break;
			case "down": worldY += attackArea.height; break;
			case "left": worldX -= attackArea.width; break;
			case "right": worldX += attackArea.width; break;
			}
			//Attack area becomes the solid area
			solidArea.width = attackArea.width;
			solidArea.height = attackArea.height;
			//Checking monster collision in relative location to new solidArea
			int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
			damageMonster(monsterIndex);
			
			//After checking the collision the original solidArea is returned to the player model
			worldX = currentWorldX;
			worldY = currentWorldY;
			solidArea.width = solidAreaWidth;
			solidArea.height = solidAreaHeight;
		}
		if(spriteCounter > 25) {
			spriteNum = 1;
			spriteCounter = 0;
			attacking = false;
		}
	}
	public void pickUpObject(int i) {
	    if(i != 999) {
	    	
	    	//Pick up only
	    	if(gp.obj[i].type == type_pickupOnly) {
	    		
	    		gp.obj[i].use(this);
	    		gp.obj[i] = null;
	    	}
	    	
	    	//Inventory Items
	    	else {
	        String text;
	        if(inventory.size() != maxInventorySize) {
	            inventory.add(gp.obj[i]);
	            gp.playSE(2);
	            text = "Got a " + gp.obj[i].name + "!";
	        }
	        else {
	            text = "Inventory Full";
	        }
	        gp.ui.addMessage(text);
	        if (gp.obj[i] != null) { // Check if the object is not null
	            String objectName = gp.obj[i].name; // Retrieve the name property
	            gp.obj[i] = null; // Now set gp.obj[i] to null
	            switch(objectName) {
	                case "Key":
	                    gp.playSE(2);
	                    hasKey++;
	                    gp.ui.messages("Key obtained!");
	                    break;
	                case "Chest":
	                    if(hasKey > 0) {
	                        hasKey--;
	                        gp.ui.messages("Chest Opened!");
	                    }
	                    else {
	                        gp.ui.messages("You need a key!");
	                    }
	                    break;
	                case "Boots":
	                    speed += 1;
	                    gp.ui.messages("Speed up!");
	                    break;
	                // Add more cases as needed
	            }
	            }
	        }
	    }
	}

	public void interactNPC(int i) {
		
		if(gp.keyH.enterPressed == true) {
		
			if (i != 999) {
				attackCanceled = true;
                 gp.gameState = gp.dialogueState;
					gp.npc[i].speak();	
				}	
		}
	}
	
	public void contactMonster(int i) {
		
		if(i != 999) {
			
			if(invincible == false) {
			gp.playSE(4);
			
			int damage = gp.monster[i].attack - defense;
			if(damage < 0 ) {
				damage = 0;
			}
			
			life -= damage;
			invincible = true;
		}
	}
	}
	public void damageMonster(int i) {
		
		if(i != 999) {
			
			if(gp.monster[i].invincible == false) {
				
				gp.playSE(3);
				
				int damage = attack - gp.monster[i].defense;
				if(damage < 0 ) {
					damage = 0;
				}
				
				gp.monster[i].life -= damage;
				gp.ui.addMessage(damage + " damage!");
				
				gp.monster[i].invincible = true;
				gp.monster[i].damageReaction();
				
				if(gp.monster[i].life <= 0) {
					gp.monster[i].dying = true;
					gp.ui.addMessage("Murdered " + gp.monster[i].name + "!");
					gp.ui.addMessage("Exp " + gp.monster[i].exp);
					exp += gp.monster[i].exp;
					checkLevelUp();
				}
			}
		}
	}
	public void checkLevelUp() {
		if(exp >= nextLevelExp) {
			
			level++;
			nextLevelExp = nextLevelExp*3;
			maxLife += 2;
			strength++;
			dexterity++;
			attack = getAttack();
			defense = getDefense();
			
			gp.playSE(8);
			gp.gameState = gp.dialogueState;
			gp.ui.currentDialogue = "Look at you getting all strong " + level;
		}
	}
	public void selectItem() {
		
		int itemIndex = gp.ui.getItemIndexonSlot();
		
		if(itemIndex < inventory.size()) {
			
			Entity selectedItem = inventory.get(itemIndex);
			
			if(selectedItem.type == type_sword || selectedItem.type == type_longsword) {
				
				currentWeapon = selectedItem;
				attack = getAttack();
			}
			if(selectedItem.type == type_shield) {
				
				currentShield = selectedItem;
				defense = getDefense();
			}
			if(selectedItem.type == type_consumable) {
				
				selectedItem.use(this);
				inventory.remove(itemIndex);
			}
		}
	}
	public void draw(Graphics2D g2) {
		//g2.setColor(Color.white);
    	//below is example of character hence why size is 48 pixels (//comment this out when sprites are imported)
    	//g2.fillRect(x, y, gp.tileSize, gp.tileSize);
	
	BufferedImage image = null;
	int tempScreenX = screenX;
	int tempScreenY = screenY;
	
	switch(direction) {
	case "up":
		if(attacking == false) {
		if(spriteNum == 1) {image = up1;}
		if(spriteNum == 2) {image = up2;}
		}
		if(attacking == true) {
			if(spriteNum == 1) {image = attackUp1;}
			if(spriteNum == 2) {image = attackUp2;}
			}
	break;
	case "down":
		if(attacking == false) {
		if(spriteNum == 1) {image = down1;}
		if(spriteNum == 2) {image = down2;}
		}
		if(attacking == true) {
			if(spriteNum == 1) {image = attackDown1;}
			if(spriteNum == 2) {image = attackDown2;}
		}
	break;
	case "left":
		if(attacking == false) {
		if(spriteNum == 1) {image = left1;}
		if(spriteNum == 2) {image = left2;}
		}
		if(attacking == true) {
			if(spriteNum == 1) {image = attackLeft1;}
			if(spriteNum == 2) {image = attackLeft2;}
			}
	break;
	case "right":
		if(attacking == false) {
		if(spriteNum == 1) {image = right1;}
		if(spriteNum == 2) {image = right2;}
		}
		if(attacking == true) {
			if(spriteNum == 1) {image = attackRight1;}
			if(spriteNum == 2) {image = attackRight2;}
			}
	}
	
	if(invincible == true) {
		g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
	}
	
	g2.drawImage(image, tempScreenX, tempScreenY,  null);
	
	//Reset alpha
	
	g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
	
	
	
	//Debug damage
	/*
	 * g2.setFont(new Font("ITCGOTHIC", Font.PLAIN, 26)); g2.setColor(Color.white);
	 * g2.drawString("Invincible:"+invincibleCounter, 10, 400);
	 */
	
	
	}
}
