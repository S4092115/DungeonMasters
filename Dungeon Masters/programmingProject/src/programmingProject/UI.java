package programmingProject;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;
import java.util.ArrayList;

import object.OBJ_Key;
import object.OBJ_Heart;
import entity.Entity;

public class UI {

	Graphics2D g2;
	GamePanel gp;
	Font ITCGOTHIC;
	BufferedImage keyImage;
	BufferedImage heart_full, heart_half, heart_empty;
	public boolean messageOn = false;
	public String messages = "";
	ArrayList<String> message = new ArrayList<>();
	ArrayList<Integer> messageCounter = new ArrayList<>();
	int messageCounting = 0;
	public boolean gamefinished = false;
	public String currentDialogue = "";
	public int commandNum = 0;
	public int slotCol = 0;
	public int slotRow = 0;
	int subState = 0;

	double playTime;
	DecimalFormat dFormat = new DecimalFormat("#0.00");

	// Flag to track whether the key has been obtained
	boolean keyObtained = false;

	public UI(GamePanel gp) {
		this.gp = gp;

		ITCGOTHIC = new Font("ITCGOTHIC", Font.PLAIN, 1);
		// Create the key only if it hasn't been obtained yet
		if (!keyObtained) {
			OBJ_Key key = new OBJ_Key(gp);
			keyImage = key.image;
		}

		// Create HUD
		Entity heart = new OBJ_Heart(gp);
		heart_full = heart.image;
		heart_half = heart.image2;
		heart_empty = heart.image3;
	}

	public void addMessage(String text) {

		message.add(text);
		messageCounter.add(0);
	}

	public void draw(Graphics2D g2) {
		this.g2 = g2;
		g2.setFont(ITCGOTHIC);
		g2.setColor(Color.DARK_GRAY);
		// Draw the key only if it hasn't been obtained yet
		if (!keyObtained && keyImage != null) {
			g2.drawImage(keyImage, gp.tileSize / 3, gp.tileSize / 2, gp.tileSize, gp.tileSize, null);
			g2.drawString("x " + gp.player.hasKey, 74, 65);
		}

		// Rest of your draw method remains the same...
		// Play State
		if(gp.gameState == gp.playState) {
		    drawPlayerLife();
			drawMessage();
		}
		// Pause State
		if(gp.gameState == gp.pauseState) {
			drawPlayerLife();
		}
		// Dialogue State
		if(gp.gameState == gp.dialogueState) {
			drawDialogueScreen();
			drawPlayerLife();
		}

		// Title State
		if(gp.gameState == gp.titleState) {
			drawTitleScreen();
		}
		// Character State/Status
		if(gp.gameState == gp.characterState) {
			drawCharacterScreen();
			drawInventory();
		
		  //Playtime 
		  playTime += (double)1/60;
		  
		  if(messageOn == true) { g2.setFont(g2.getFont().deriveFont(30F));
		  g2.drawString(messages, gp.tileSize/2, gp.tileSize*5);
		  
		  messageCounting++;
		  
		 if(messageCounting > 120) { messageCounting = 0; messageOn = false; } }
	


		}
		//Options State
		if(gp.gameState == gp.optionsState) {
			drawOptionsScreen();
		}
	}

	public void drawPlayerLife() {
		int x = gp.tileSize / 2 - 20;
		int y = gp.tileSize / 2;
		int i = 0;

		// Draw max life
		while (i < gp.player.maxLife / 2) {
			g2.drawImage(heart_empty, x, y, null);
			i++;
			x += gp.tileSize;
		}

		// Reset
		x = gp.tileSize / 2 - 20;
		y = gp.tileSize / 2;
		i = 0;

		// Draw current health
		while (i < gp.player.life) {
			g2.drawImage(heart_half, x, y, null);
			i++;
			if (i < gp.player.life) {
				g2.drawImage(heart_full, x, y, null);
			}
			i++;
			x += gp.tileSize;
		}
	}

	public void drawMessage() {

		int messageX = gp.tileSize;
		int messageY = gp.tileSize * 4;
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 32F));

		for (int i = 0; i < message.size(); i++) {

			if (message.get(i) != null) {

				g2.setColor(Color.white);
				g2.drawString(message.get(i), messageX+2, messageY+2);

				g2.setColor(Color.black);
				g2.drawString(message.get(i), messageX, messageY);

				int counter = messageCounter.get(i) + 1; // More complex messageCounter++;
				messageCounter.set(i, counter); // Set the counter to the Array made in top of class variables
				messageY += 50;

				if (messageCounter.get(i) > 180) {
					message.remove(i);
					messageCounter.remove(i);
				}
			}
		}
	}

	public void drawDialogueScreen() {
		// Window
		int x = gp.tileSize * 2;
		int y = gp.tileSize / 2;
		int width = gp.screenWidth - (gp.tileSize * 4);
		int height = gp.tileSize * 5;
		drawSubWindow(x, y, width, height);

		g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 32F));
		x += gp.tileSize;
		y += gp.tileSize;

		for (String line : currentDialogue.split("\n")) {
			g2.drawString(line, x, y);
			y += 40;
		}
	}

	public void drawCharacterScreen() {

		// Create a frame/ sub window
		final int frameX = gp.tileSize*2;
		final int frameY = gp.tileSize;
		final int frameWidth = gp.tileSize * 5;
		final int frameHeight = gp.tileSize * 10;
		drawSubWindow(frameX, frameY, frameWidth, frameHeight);

		// Text with sub window
		g2.setColor(Color.white);
		g2.setFont(g2.getFont().deriveFont(32F));

		int textX = frameX + 20;
		int textY = frameY + gp.tileSize;
		final int lineHeight = 35;

		// Names
		g2.drawString("Level", textX, textY);
		textY += lineHeight;
		g2.drawString("Life", textX, textY);
		textY += lineHeight;
		g2.drawString("Strength", textX, textY);
		textY += lineHeight;
		g2.drawString("Dexterity", textX, textY);
		textY += lineHeight;
		g2.drawString("Attack", textX, textY);
		textY += lineHeight;
		g2.drawString("Defense", textX, textY);
		textY += lineHeight;
		g2.drawString("Exp", textX, textY);
		textY += lineHeight;
		g2.drawString("Next Level", textX, textY);
		textY += lineHeight;
		g2.drawString("Coin", textX, textY);
		textY += lineHeight + 20;
		g2.drawString("Weapon", textX, textY);
		textY += lineHeight + 15;
		g2.drawString("Shield", textX, textY);
		textY += lineHeight;

		// Values
		int tailX = (frameX + frameWidth) - 30;
		// Reset textY
		textY = frameY + gp.tileSize;
		String value;

		value = String.valueOf(gp.player.level);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.life + "/" + gp.player.maxLife);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.strength);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.dexterity);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.attack);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.defense);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.exp);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.nextLevelExp);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		value = String.valueOf(gp.player.coin);
		textX = getXforAligntoRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		g2.drawImage(gp.player.currentWeapon.down1, tailX - gp.tileSize, textY - 15, null);
		textY += gp.tileSize;
		g2.drawImage(gp.player.currentShield.down1, tailX - gp.tileSize, textY - 14, null);
	}

	public void drawInventory (){
	    //frame
	    int frameX = gp.tileSize*12;
	    int frameY = gp.tileSize;
	    int frameWidth = gp.tileSize*6;
	    int frameHeight = gp.tileSize + 230;
	    drawSubWindow(frameX,frameY,frameWidth,frameHeight);

	    //slot
	    final int slotXstart = frameX + 20;
	    final int slotYstart = frameY + 20;
	    int slotX = slotXstart;
	    int slotY = slotYstart;
	    int slotSize = gp.tileSize+3;

	    // Draw players items 
	    for(int i =0; i < gp.player.inventory.size(); i++){
	    	
	    	//Equip Cursor
	    	if(gp.player.inventory.get(i) == gp.player.currentWeapon ||
	    	gp.player.inventory.get(i) == gp.player.currentShield) {
	    		g2.setColor(new Color(240,190,90));
	    		g2.fillRoundRect(slotX, slotY, gp.tileSize, gp.tileSize, 10, 10);
	    	}
	    	
	    	
	        g2.drawImage(gp.player.inventory.get(i).down1, slotX,slotY,null);

	        slotX += gp.tileSize;
	        if(i == 4 || i == 9 || i== 14){
	            slotX = slotXstart;
	            slotY += slotSize;
	        }

	    }

	    //Cursor 
	    int cursorX = slotXstart + (gp.tileSize*slotCol); // 0 - 4 across 
	    int cursorY= slotYstart +(gp.tileSize*slotRow); //0-3 down 
	    int cursorWidth = gp.tileSize;
	    int cursorHeight = gp.tileSize;

	    //draw cursor
	    g2.setColor(Color.white);
	    g2.setStroke(new BasicStroke(3));
	    g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10,10);
	    
	    //description frame 
	    int dFrameX = frameX;
	    int dFrameY = frameY + frameHeight;
	    int dFrameWidth = frameWidth;
	    int dFrameHeight = gp.tileSize*3;
	    
	    // DRAW description text 
	    int textX =dFrameX +20;
	    int textY =dFrameY +gp.tileSize;
	    g2.setFont(g2.getFont().deriveFont(28F));

	    int itemIndex = getItemIndexonSlot();
	    if(itemIndex<gp.player.inventory.size()){
	    	
	    	drawSubWindow(dFrameX,dFrameY,dFrameWidth,dFrameHeight);
	    	
	        for(String line: gp.player.inventory.get(itemIndex).description.split("\n")) {
	            g2.drawString(line, textX, textY);
	            textY += 32;
	        }
	    }

	}
	public void drawOptionsScreen() {
		
		g2.setColor(Color.white);
		g2.setFont(g2.getFont().deriveFont(32F));
		
		int frameX = gp.tileSize*6;
		int frameY = gp.tileSize;
		int frameWidth = gp.tileSize*8;
		int frameHeight = gp.tileSize*10;
		drawSubWindow(frameX,frameY,frameWidth,frameHeight);
		
		switch(subState) {
		case 0: options_top(frameX, frameY); break;
		case 1: options_fullScreenNotification(frameX, frameY); break;
		case 2: options_control(frameX, frameY); break;
		case 3: options_endGameConfirmation(frameX, frameY); break;
		}
		
		gp.keyH.enterPressed = false;
	}
	public void options_top(int frameX, int frameY) {
		
		int textX;
		int textY;
		
		//Title
		String text = "Options";
		textX = gp.tileSize + 365;
	    textY = frameY + gp.tileSize;
	    g2.drawString(text, textX, textY);
	    
	    //Fullscreen On/Off
	    textX = frameX + gp.tileSize;
	    textY += gp.tileSize*2;
	    g2.drawString("FullScreen", textX, textY);
	    if(commandNum == 0) {
	    	g2.drawString(">", textX - 25, textY);
	    	if(gp.keyH.enterPressed == true) {
	    		if(gp.fullScreenOn == false) {
	    			gp.fullScreenOn = true;
	    		}
	    		else if(gp.fullScreenOn == true) {
	    			gp.fullScreenOn = false;
	    		}
	    		subState = 1;
	    	}
	    }
	    
	    //Music
	    textY += gp.tileSize;
	    g2.drawString("Music", textX, textY);
	    if(commandNum == 1) {
	    	g2.drawString(">", textX - 25, textY);
	    }
	    
	    //Sound Effects
	    textY += gp.tileSize;
	    g2.drawString("Sound Eff.", textX, textY);
	    if(commandNum == 2) {
	    	g2.drawString(">", textX - 25, textY);
	    }
	    
	    //Controls
	    textY += gp.tileSize;
	    g2.drawString("Controls", textX, textY);
	    if(commandNum == 3) {
	    	g2.drawString(">", textX - 25, textY);
	    	if(gp.keyH.enterPressed == true) {
	    		subState = 2;
	    		commandNum = 0;
	    	}
	    }
	    
	    //Quit Game
	    textY += gp.tileSize;
	    g2.drawString("Quit Game", textX, textY);
	    if(commandNum == 4) {
	    	g2.drawString(">", textX - 25, textY);
	    	if(gp.keyH.enterPressed == true) {
	    		subState = 3;
	    		commandNum = 0;
	    	}
	    }
	    
	    //Back Option
	    textY += gp.tileSize*2;
	    g2.drawString("Back", textX, textY);
	    if(commandNum == 5) {
	    	g2.drawString(">", textX - 25, textY);
	    	if(gp.keyH.enterPressed == true) {
	    		gp.gameState = gp.playState;
	    		commandNum = 0;
	    	}
	    }
	    
	    //FullScreen CheckBox
	    textX = frameX + (int)(gp.tileSize*4.5);
	    textY = frameY + gp.tileSize*2 + 24;
	    g2.setStroke(new BasicStroke(3));
	    g2.drawRect(textX, textY, 24, 24);
	    if(gp.fullScreenOn == true) {
	    	g2.fillRect(textX, textY, 24, 24);
	    }
	
	   //Music Volume
       textY += gp.tileSize;
       g2.drawRect(textX, textY, 120, 24); //120/5 = 24
       int volumeWidth = 24 * gp.music.volumeScale;
       g2.fillRect(textX, textY, volumeWidth, 24);
	
	//Sound Effect
    textY += gp.tileSize;
    g2.drawRect(textX, textY, 120, 24);
    volumeWidth = 24 * gp.se.volumeScale;
    g2.fillRect(textX, textY, volumeWidth, 24);
	} 
	public void options_fullScreenNotification(int frameX, int frameY) {
		
		int textX = frameX + gp.tileSize;
		int textY = frameY + gp.tileSize*3;
		
		currentDialogue = "Please restart game \nto initate effect.";
		
		for(String line: currentDialogue.split("\n")) {
			g2.drawString(line,textX, textY);
			textY += 40;
		}
		
		//Back
		textY = frameY + gp.tileSize*9;
		g2.drawString("Back", textX, textY);
		if(commandNum == 0) {
			g2.drawString(">", textX - 25, textY);
			if(gp.keyH.enterPressed == true) {
				subState = 0;
			}
		}
	}
	public void options_control(int frameX, int frameY) {
		
		int textX;
		int textY;
		
		//Title
		String text = "Controls";
		textX = gp.tileSize + 365;
		textY = frameY + gp.tileSize;
		g2.drawString(text, textX, textY);
		
		textX = frameX + gp.tileSize;
		textY += gp.tileSize;
		g2.drawString("Move", textX, textY); textY+= gp.tileSize;
		g2.drawString("Attack/Interact", textX, textY); textY+= gp.tileSize;
		g2.drawString("Inventory/HUD", textX, textY); textY+= gp.tileSize;
		g2.drawString("Pause", textX, textY); textY+= gp.tileSize;
		g2.drawString("Menu", textX, textY); textY+= gp.tileSize;
		
		textX = frameX + gp.tileSize*6;
		textY = frameY + gp.tileSize*2;
		g2.drawString("WASD", textX-5, textY); textY+= gp.tileSize;
		g2.drawString("Enter", textX, textY); textY+= gp.tileSize;
		g2.drawString("I", textX, textY); textY+= gp.tileSize;
		g2.drawString("P", textX, textY); textY+= gp.tileSize;
		g2.drawString("Esc", textX, textY); textY+= gp.tileSize;
		
		//Back
		textX = frameX + gp.tileSize;
		textY = frameY + gp.tileSize*9;
		g2.drawString("Back", textX, textY);
		if(commandNum == 0) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.enterPressed == true) {
				subState = 0;
				commandNum = 3;
			}
		}
	}
	public void options_endGameConfirmation(int frameX, int frameY) {
		
		
		int textX = frameX + gp.tileSize;
		int textY = frameY + gp.tileSize*3;
		
		currentDialogue = "Quit the game and \nreturn to title screen?";
		
		for(String line: currentDialogue.split("\n")) {
		g2.drawString(line, textX, textY);
		textY += 40;
	}
		
		//Yes
		String text = "Yes";
		textX = gp.tileSize + 365;
		textY += gp.tileSize*3;
		g2.drawString(text, textX, textY);
		if(commandNum == 0) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.enterPressed == true) {
				subState = 0;
				gp.gameState = gp.titleState;
			}
		}
		
		//No
		text = "No";
		textX = gp.tileSize + 365;
		textY += gp.tileSize+10;
		g2.drawString(text, textX, textY);
		if(commandNum == 1) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.enterPressed == true) {
				subState = 0;
				commandNum = 4;
			}
		}
	}
	
	public int getItemIndexonSlot(){
	    int itemIndex = slotCol+(slotRow*5);
	    return itemIndex;
	}	
	public void drawSubWindow(int x, int y, int width, int height) {
		Color c = new Color(0, 0, 0, 200);
		g2.setColor(c);
		g2.fillRoundRect(x, y, width, height, 35, 35);

		c = new Color(255, 255, 255);
		g2.setColor(c);
		g2.setStroke(new BasicStroke(5));
		g2.drawRoundRect(x + 5, y + 5, width - 10, height, 35, 35);
	}

	public int getXforAligntoRightText(String text, int tailX) {

		int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
		int x = tailX - length;
		return x;
	}

	public void drawTitleScreen() {
		g2.setColor(new Color(216, 66, 66));
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
		// title name
		g2.setFont(g2.getFont().deriveFont(Font.ITALIC, 75));
		String text = "Dungeon Masters";
		int x = 90;
		int y = 200;
		// shadow
		g2.setColor(Color.black);
		g2.drawString(text, x + 5, y + 5);
		// main colour
		g2.setColor(Color.lightGray);
		g2.drawString(text, x, y);

		// Image of character
		x = gp.screenWidth / 2 + 100;
		y += gp.tileSize * 2;
		g2.drawImage(gp.player.down1, x, y, gp.tileSize * 2, gp.tileSize * 2, null);

		// Menu
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 60));

		text = "New Game";
		x = 100;
		y = 350;
		g2.drawString(text, x, y);
		if (commandNum == 0) {
			g2.drawString(">", 50, 350);
		}

		text = "Quit Game";
		x = 100;
		y = 450;
		g2.drawString(text, x, y);
		if (commandNum == 1) {
			g2.drawString(">", 50, 450);
		}
	}

	// Method to obtain the key
	public void obtainKey() {
		keyObtained = true;
		keyImage = null; // Set keyImage to null to remove it from the map
	}

	public void messages(String string) {
		// TODO Auto-generated method stub

	}

}
