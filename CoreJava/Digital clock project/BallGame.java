import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class BallGame extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BALL_SIZE = 40;
    private static final int ANIMATION_DELAY = 30;
    
    private Color currentColor = Color.RED;
    private Color targetColor = Color.BLUE;
    private int ball1X = 100, ball1Y = 100;
    private int ball2X = 300, ball2Y = 300;
    private int ball1DX = 5, ball1DY = 5;
    private int ball2DX = 4, ball2DY = 4;
    private boolean running = false;
    private boolean winState = false;
    private Random random = new Random();
    
    private JPanel gamePanel;
    private JButton startButton, stopButton;
    private JPanel colorButtonPanel;
    
    private final Color[] colors = {
        Color.RED, Color.GREEN, Color.BLUE, 
        Color.PINK, Color.ORANGE, Color.YELLOW,
        Color.MAGENTA, Color.CYAN, Color.BLACK
    };
    
    private final String[] colorNames = {
        "Red", "Green", "Blue", 
        "Pink", "Orange", "Yellow",
        "Magenta", "Cyan", "Black"
    };

    public BallGame() {
        setTitle("Color Matching Ball Game");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        setupGamePanel();
        setupControlPanel();
        
        getContentPane().setBackground(new Color(240, 240, 240));
        setLocationRelativeTo(null);
    }
    
    private void setupGamePanel() {
        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                
                // Draw background
                g2d.setColor(new Color(245, 245, 245));
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Draw balls with shadow effect
                drawBallWithShadow(g2d, ball1X, ball1Y, currentColor);
                drawBallWithShadow(g2d, ball2X, ball2Y, currentColor);
                
                // Draw target color indicator
                drawTargetColorIndicator(g2d);
                
                // Draw win message if won
                if (winState) {
                    drawWinMessage(g2d);
                }
            }
            
            private void drawBallWithShadow(Graphics2D g2d, int x, int y, Color color) {
                // Shadow
                g2d.setColor(new Color(100, 100, 100, 50));
                g2d.fillOval(x + 3, y + 3, BALL_SIZE, BALL_SIZE);
                
                // Ball
                g2d.setColor(color);
                g2d.fillOval(x, y, BALL_SIZE, BALL_SIZE);
                
                // Highlight
                g2d.setColor(new Color(255, 255, 255, 100));
                g2d.fillOval(x + 5, y + 5, BALL_SIZE/3, BALL_SIZE/3);
            }
            
            private void drawTargetColorIndicator(Graphics2D g2d) {
                int indicatorSize = 30;
                int x = WIDTH - 100;
                int y = 20;
                
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Arial", Font.BOLD, 14));
                g2d.drawString("Target Color:", x - 100, y + indicatorSize/2 + 5);
                
                // Shadow
                g2d.setColor(new Color(100, 100, 100, 50));
                g2d.fillOval(x + 3, y + 3, indicatorSize, indicatorSize);
                
                // Color indicator
                g2d.setColor(targetColor);
                g2d.fillOval(x, y, indicatorSize, indicatorSize);
            }
            
            private void drawWinMessage(Graphics2D g2d) {
                g2d.setFont(new Font("Arial", Font.BOLD, 36));
                g2d.setColor(new Color(50, 150, 50));
                
                String message = "YOU WIN!";
                FontMetrics fm = g2d.getFontMetrics();
                int x = (WIDTH - fm.stringWidth(message)) / 2;
                int y = HEIGHT / 2;
                
                // Text shadow
                g2d.setColor(new Color(0, 0, 0, 100));
                g2d.drawString(message, x + 2, y + 2);
                
                // Main text
                g2d.setColor(new Color(50, 200, 50));
                g2d.drawString(message, x, y);
            }
        };
        
        gamePanel.setPreferredSize(new Dimension(WIDTH, HEIGHT - 100));
        add(gamePanel, BorderLayout.CENTER);
    }
    
    private void setupControlPanel() {
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BorderLayout());
        controlPanel.setBackground(new Color(220, 220, 220));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Start/Stop buttons
        JPanel startStopPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        startStopPanel.setOpaque(false);
        
        startButton = createStyledButton("Start Game", new Color(70, 130, 180));
        stopButton = createStyledButton("Stop Game", new Color(178, 34, 34));
        
        startButton.addActionListener(e -> startGame());
        stopButton.addActionListener(e -> stopGame());
        
        startStopPanel.add(startButton);
        startStopPanel.add(stopButton);
        
        // Color buttons
        colorButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        colorButtonPanel.setOpaque(false);
        
        for (int i = 0; i < colors.length; i++) {
            final int colorIndex = i;
            JButton colorButton = createColorButton(colorNames[colorIndex], colors[colorIndex]);
            colorButton.addActionListener(e -> {
                targetColor = colors[colorIndex];
                checkWinCondition();
                gamePanel.repaint();
            });
            colorButtonPanel.add(colorButton);
        }
        
        controlPanel.add(startStopPanel, BorderLayout.NORTH);
        controlPanel.add(colorButtonPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bgColor.darker(), 2),
            BorderFactory.createEmptyBorder(8, 20, 8, 20)
        ));
        return button;
    }
    
    private JButton createColorButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 12));
        button.setBackground(color);
        
        float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        button.setForeground(hsb[2] < 0.5 ? Color.WHITE : Color.BLACK);
        
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return button;
    }
    
    private void startGame() {
        if (!running) {
            running = true;
            new GameThread().start();
        }
    }
    
    private void stopGame() {
        running = false;
    }
    
    private void checkWinCondition() {
        winState = currentColor.equals(targetColor);
    }
    
    private class GameThread extends Thread {
        @Override
        public void run() {
            while (running) {
                moveBalls();
                changeColorRandomly();
                checkWinCondition();
                gamePanel.repaint();
                
                try {
                    Thread.sleep(ANIMATION_DELAY);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        
        private void moveBalls() {
            // Ball 1 movement
            ball1X += ball1DX;
            ball1Y += ball1DY;
            
            if (ball1X <= 0 || ball1X >= WIDTH - BALL_SIZE) {
                ball1DX = -ball1DX;
            }
            if (ball1Y <= 0 || ball1Y >= gamePanel.getHeight() - BALL_SIZE) {
                ball1DY = -ball1DY;
            }
            
            // Ball 2 movement
            ball2X += ball2DX;
            ball2Y += ball2DY;
            
            if (ball2X <= 0 || ball2X >= WIDTH - BALL_SIZE) {
                ball2DX = -ball2DX;
            }
            if (ball2Y <= 0 || ball2Y >= gamePanel.getHeight() - BALL_SIZE) {
                ball2DY = -ball2DY;
            }
        }
        
        private void changeColorRandomly() {
            if (random.nextInt(20) == 0) {
                currentColor = colors[random.nextInt(colors.length)];
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BallGame game = new BallGame();
            game.setVisible(true);
        });
    }
}