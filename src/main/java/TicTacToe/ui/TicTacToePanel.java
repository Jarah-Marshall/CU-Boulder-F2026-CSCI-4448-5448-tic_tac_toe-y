package TicTacToe.ui;

import TicTacToe.SymbolType;
import TicTacToe.TicTacToe;
import TicTacToe.Grid.Square;
import TicTacToe.Player.Player;
import TicTacToe.observers.TicTacToeListener;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

//TicTacToe Application and Panel were generated using IntelliJ's Junie with the default model.
//The supplied prompt was: This is a tic tac toe game. Implement a java2d user interface where the user
// can click on a square on their turn and place their symbol

public class TicTacToePanel extends JPanel implements TicTacToeListener {
    private static final int BOARD_DIMENSION = 3;
    private static final int BOARD_MARGIN = 20;
    private static final int STATUS_HEIGHT = 48;
    static final Color X_COLOR = new Color(231, 111, 81);
    static final Color O_COLOR = new Color(42, 157, 143);
    private static final Color GRID_COLOR = new Color(38, 70, 83);

    private final TicTacToe game;
    private final SymbolType[] symbols = new SymbolType[BOARD_DIMENSION * BOARD_DIMENSION];
    private String statusText;

    public TicTacToePanel(TicTacToe game){
        this.game = game;
        this.statusText = "Turn: " + game.getCurrentPlayer().getSymbol();
        setBackground(Color.WHITE);
        setPreferredSize(new java.awt.Dimension(420, 480));
        game.addObserver(this);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event){
                Rectangle boardBounds = getBoardBounds();
                if(!boardBounds.contains(event.getPoint())){
                    return;
                }
                int column = (event.getX() - boardBounds.x) * BOARD_DIMENSION / boardBounds.width;
                int row = (event.getY() - boardBounds.y) * BOARD_DIMENSION / boardBounds.height;
                int position = row * BOARD_DIMENSION + column + 1;
                if(TicTacToePanel.this.game.makeMove(position)){
                    repaint();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics graphics){
        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics.create();
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Rectangle boardBounds = getBoardBounds();
        if(boardBounds.width > 0){
            drawBoard(graphics2D, boardBounds);
            drawSymbols(graphics2D, boardBounds);
        }
        drawStatus(graphics2D, boardBounds);
        graphics2D.dispose();
    }

    Rectangle getBoardBounds(){
        int availableWidth = getWidth() - 2 * BOARD_MARGIN;
        int availableHeight = getHeight() - STATUS_HEIGHT - 2 * BOARD_MARGIN;
        int sideLength = Math.max(0, Math.min(availableWidth, availableHeight));
        sideLength -= sideLength % BOARD_DIMENSION;
        return new Rectangle((getWidth() - sideLength) / 2, BOARD_MARGIN, sideLength, sideLength);
    }

    private void drawBoard(Graphics2D graphics, Rectangle bounds){
        graphics.setColor(GRID_COLOR);
        graphics.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for(int line = 1; line < BOARD_DIMENSION; line++){
            int x = bounds.x + line * bounds.width / BOARD_DIMENSION;
            int y = bounds.y + line * bounds.height / BOARD_DIMENSION;
            graphics.drawLine(x, bounds.y, x, bounds.y + bounds.height);
            graphics.drawLine(bounds.x, y, bounds.x + bounds.width, y);
        }
    }

    private void drawSymbols(Graphics2D graphics, Rectangle bounds){
        int cellWidth = bounds.width / BOARD_DIMENSION;
        int cellHeight = bounds.height / BOARD_DIMENSION;
        for(int position = 0; position < symbols.length; position++){
            SymbolType symbol = symbols[position];
            if(symbol == null){
                continue;
            }
            int row = position / BOARD_DIMENSION;
            int column = position % BOARD_DIMENSION;
            int cellX = bounds.x + column * cellWidth;
            int cellY = bounds.y + row * cellHeight;
            int inset = Math.min(cellWidth / 5, cellWidth / 3);
            int markSize = cellWidth - 2 * inset;
            graphics.setColor(symbol == SymbolType.X ? X_COLOR : O_COLOR);
            graphics.setStroke(new BasicStroke(Math.max(2, cellWidth / 14), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            if(symbol == SymbolType.X){
                graphics.drawLine(cellX + inset, cellY + inset, cellX + cellWidth - inset, cellY + cellHeight - inset);
                graphics.drawLine(cellX + cellWidth - inset, cellY + inset, cellX + inset, cellY + cellHeight - inset);
            }
            else{
                graphics.drawOval(cellX + inset, cellY + inset, markSize, markSize);
            }
        }
    }

    private void drawStatus(Graphics2D graphics, Rectangle bounds){
        graphics.setColor(GRID_COLOR);
        graphics.setFont(getFont().deriveFont(Font.BOLD, 18f));
        FontMetrics metrics = graphics.getFontMetrics();
        int x = (getWidth() - metrics.stringWidth(statusText)) / 2;
        int y = Math.min(getHeight() - 8, bounds.y + bounds.height + 34);
        graphics.drawString(statusText, x, y);
    }

    @Override
    public void moveMade(Player player, Square square){
        symbols[square.getPosition() - 1] = player.getSymbol();
        if(!game.isGameOver()){
            statusText = "Turn: " + game.getCurrentPlayer().getSymbol();
        }
        repaint();
    }

    @Override
    public void winnerDetermined(Player player){
        statusText = player.getSymbol() + " wins!";
        repaint();
    }

    @Override
    public void tieDetermined(){
        statusText = "It's a tie!";
        repaint();
    }
}
