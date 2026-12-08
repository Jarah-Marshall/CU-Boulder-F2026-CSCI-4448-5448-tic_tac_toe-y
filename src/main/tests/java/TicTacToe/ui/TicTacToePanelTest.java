package TicTacToe.ui;

import TicTacToe.SymbolType;
import TicTacToe.TicTacToe;
import TicTacToe.Player.Player;
import org.junit.Test;

import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TicTacToePanelTest {
    @Test
    public void mouseClicksPlaceSymbolsAndOccupiedSquareIsIgnored(){
        TicTacToePanel panel = createPanel();
        panel.setSize(360, 420);
        Rectangle bounds = panel.getBoardBounds();
        int cellCenter = bounds.width / 6;
        click(panel, bounds.x + cellCenter, bounds.y + cellCenter);
        int xPixelsAfterFirstMove = countPixels(render(panel), TicTacToePanel.X_COLOR);
        assertTrue(xPixelsAfterFirstMove > 0);

        click(panel, bounds.x + cellCenter, bounds.y + cellCenter);
        assertEquals(xPixelsAfterFirstMove, countPixels(render(panel), TicTacToePanel.X_COLOR));
        assertEquals(0, countPixels(render(panel), TicTacToePanel.O_COLOR));

        click(panel, bounds.x + bounds.width / 2, bounds.y + bounds.height / 2);
        assertTrue(countPixels(render(panel), TicTacToePanel.O_COLOR) > 0);
    }

    @Test
    public void boardBoundariesAndResizingUseCurrentCoordinates(){
        TicTacToePanel panel = createPanel();
        panel.setSize(360, 420);
        Rectangle initialBounds = panel.getBoardBounds();
        click(panel, initialBounds.x - 1, initialBounds.y + 1);
        click(panel, initialBounds.x + initialBounds.width, initialBounds.y + 1);
        assertEquals(0, countPixels(render(panel), TicTacToePanel.X_COLOR));

        click(panel, initialBounds.x, initialBounds.y);
        assertTrue(countPixels(render(panel), TicTacToePanel.X_COLOR) > 0);

        panel.setSize(600, 400);
        Rectangle resizedBounds = panel.getBoardBounds();
        click(panel, resizedBounds.x + resizedBounds.width * 5 / 6,
                resizedBounds.y + resizedBounds.height * 5 / 6);
        assertTrue(countPixels(render(panel), TicTacToePanel.O_COLOR) > 0);
    }

    private TicTacToePanel createPanel(){
        TicTacToe game = TicTacToe.getNewBuilder()
                .addPlayer(new Player(SymbolType.X))
                .addPlayer(new Player(SymbolType.O))
                .build();
        return new TicTacToePanel(game);
    }

    private void click(TicTacToePanel panel, int x, int y){
        panel.dispatchEvent(new MouseEvent(panel, MouseEvent.MOUSE_PRESSED, System.currentTimeMillis(),
                0, x, y, 1, false, MouseEvent.BUTTON1));
    }

    private BufferedImage render(TicTacToePanel panel){
        BufferedImage image = new BufferedImage(panel.getWidth(), panel.getHeight(), BufferedImage.TYPE_INT_ARGB);
        panel.paint(image.getGraphics());
        return image;
    }

    private int countPixels(BufferedImage image, java.awt.Color color){
        int count = 0;
        for(int y = 0; y < image.getHeight(); y++){
            for(int x = 0; x < image.getWidth(); x++){
                if(image.getRGB(x, y) == color.getRGB()){
                    count++;
                }
            }
        }
        return count;
    }
}
