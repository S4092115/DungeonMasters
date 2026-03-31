//package programmingProject;

/*
 * import java.awt.Color; import java.awt.Font; import java.awt.Graphics2D;
 * 
 * public class DialogueSystem {
 * 
 * // Font for dialogue text private static final Font DIALOGUE_FONT = new
 * Font("Arial", Font.PLAIN, 20);
 * 
 * // Method to draw dialogue text on the screen public static void
 * drawDialogue(Graphics2D g2, String text, int x, int y, int width, int height)
 * { // Set font for dialogue text g2.setFont(DIALOGUE_FONT);
 * 
 * // Set color for dialogue text g2.setColor(Color.WHITE);
 * 
 * // Wrap text to fit within the specified width String[] lines =
 * wrapText(text, g2.getFontMetrics(), width);
 * 
 * // Draw each line of dialogue text int lineHeight =
 * g2.getFontMetrics().getHeight(); for (int i = 0; i < lines.length; i++) {
 * g2.drawString(lines[i], x, y + i * lineHeight); } }
 * 
 * // Method to wrap text to fit within a specified width private static
 * String[] wrapText(String text, java.awt.FontMetrics fm, int width) {
 * StringBuilder sb = new StringBuilder(); String[] words = text.split("\\s+");
 * int lineWidth = 0; for (String word : words) { int wordWidth =
 * fm.stringWidth(word + " "); if (lineWidth + wordWidth <= width) {
 * sb.append(word).append(" "); lineWidth += wordWidth; } else {
 * sb.append("\n").append(word).append(" "); lineWidth = wordWidth; } } return
 * sb.toString().split("\n"); } }
 */
