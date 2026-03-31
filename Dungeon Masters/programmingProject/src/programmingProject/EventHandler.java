package programmingProject;

import java.awt.Rectangle;

public class EventHandler {

    GamePanel gp;
    EventRect eventRect[][];
    boolean pitDamageApplied; //To track whether pit damage has been applied
    
    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {
        this.gp = gp;
        
        eventRect = new EventRect[gp.maxWorldCol][gp.maxWorldRow];
        
        int col =0;
        int row = 0;
        while(col < gp.maxWorldCol && row < gp.maxWorldRow) {
        	

            eventRect[col][row] = new EventRect();
            eventRect[col][row].x = 23;
            eventRect[col][row].y = 23;
            eventRect[col][row].width = 2;
            eventRect[col][row].height = 2;
            eventRect[col][row].eventRectDefaultX = eventRect[col][row].x;
            eventRect[col][row].eventRectDefaultY = eventRect[col][row].y;
            
            col++;
            if(col == gp.maxWorldCol) {
            	col = 0;
            	row++;
            }
        }

        
        pitDamageApplied = false; // Initialize pit damage flag
    }

    public void checkEvent() {
    	//Check if player is at least 1 tile from previous event
    	int xDistance = Math.abs(gp.player.worldX - previousEventX);
    	int yDistance = Math.abs(gp.player.worldY - previousEventY);
    	int distance = Math.max(xDistance, yDistance);
    	if(distance > gp.tileSize) {
    		canTouchEvent = true;
    	}
    	
    	if(canTouchEvent == true ) {
            if (hit(32, 27, "any") && !pitDamageApplied) { // Check if hit and damage not already applied
                damagePit(gp.dialogueState);
    	}
    	}
        
        if (hit(28, 27, "any") && gp.keyH.enterPressed) { // Check if hit healing pool and Enter key pressed
            healingPotion(gp.dialogueState);
        }
    }

    public boolean hit(int col, int row, String reqDirection) {
        boolean hit = false;

        gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
        gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
        eventRect[col][row].x = col * gp.tileSize + eventRect[col][row].x;
        eventRect[col][row].y = row * gp.tileSize + eventRect[col][row].y;
        if (gp.player.solidArea.intersects(eventRect[col][row])) {
            if (gp.player.direction.equals(reqDirection) || reqDirection.equals("any")) {
                hit = true;
                
                previousEventX = gp.player.worldX;
                previousEventY = gp.player.worldY;
            }
        }
        gp.player.solidArea.x = gp.player.solidAreaDefaultX;
        gp.player.solidArea.y = gp.player.solidAreaDefaultY;
        eventRect[col][row].x = eventRect[col][row].eventRectDefaultX;
        eventRect[col][row].y = eventRect[col][row].eventRectDefaultY;

        return hit;
    }

    public void damagePit(int gameState) {
        gp.gameState = gameState;
        gp.playSE(6);
        gp.ui.currentDialogue = "You tripped on a rock and hit \nyour head";
        gp.player.life -= 1;
        canTouchEvent = false;
    }

    public void healingPotion(int gameState) {
        gp.gameState = gameState;
        gp.player.attackCanceled = true;
        gp.playSE(7);
        gp.ui.currentDialogue = "Don't abuse it but I'll keep ya healthy \nTHEY'RE BACK!";
        gp.player.life = gp.player.maxLife;
        gp.aSetter.setMonster();
    }
}
