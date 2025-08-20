import java.awt.*;
import java.awt.event.*;

public class Game extends Frame implements ActionListener {
    // Game variables
    int x1 = 20, x2 = 60, y1 = 30, y2 = 200, w = 0;
    int z1, z2;
    Color cl = Color.BLACK, c2 = Color.BLACK;
    
    // UI Components
    Panel controlPanel, colorPanel;
    Button startBtn, stopBtn;
    Button[] colorBtns;

    public Game() {
        // Frame setup
        setTitle("Color Ball Game");
        setLayout(new BorderLayout());
        setBackground(Color.LIGHT_GRAY);
        
        // Control Panel (START/STOP)
        controlPanel = new Panel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        
        startBtn = new Button("START");
        stopBtn = new Button("STOP");
        
        // Set button sizes
        Dimension btnSize = new Dimension(120, 50);
        startBtn.setPreferredSize(btnSize);
        stopBtn.setPreferredSize(btnSize);
        
        // Set button fonts
        Font btnFont = new Font("Arial", Font.BOLD, 16);
        startBtn.setFont(btnFont);
        stopBtn.setFont(btnFont);
        
        controlPanel.add(startBtn);
        controlPanel.add(stopBtn);
        
        // Color Selection Panel
        colorPanel = new Panel();
        colorPanel.setLayout(new GridLayout(2, 4, 15, 15)); // 2 rows, 4 columns
        
        String[] colors = {"RED", "GREEN", "BLUE", "PINK", 
                          "ORANGE", "YELLOW", "MAGENTA", "BLACK"};
        colorBtns = new Button[colors.length];
        
        for (int i = 0; i < colors.length; i++) {
            colorBtns[i] = new Button(colors[i]);
            colorBtns[i].setPreferredSize(new Dimension(100, 50));
            colorBtns[i].setFont(btnFont);
            colorBtns[i].addActionListener(this);
            colorPanel.add(colorBtns[i]);
        }
        
        // Add padding around color buttons
        Panel colorContainer = new Panel();
        colorContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 20));
        colorContainer.add(colorPanel);
        
        // Add components to frame
        add(controlPanel, BorderLayout.NORTH);
        add(colorContainer, BorderLayout.CENTER);
        
        // Add action listeners
        startBtn.addActionListener(this);
        stopBtn.addActionListener(this);
        
        // Frame settings
        setSize(800, 300);
        centerFrame();
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        
        setVisible(true);
    }
    
    private void centerFrame() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screenSize.width - getWidth()) / 2, 
                   (screenSize.height - getHeight()) / 2);
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(cl);
        g.fillOval(x1, y1, 50, 50);
        g.fillOval(x2, y2, 50, 50);
        z1 = cl.getRGB();
        if (z1 == z2) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("YOU WIN!", getWidth()/2 - 60, 80);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startBtn) {
            w = 1;
            startAllThreads();
        } else if (e.getSource() == stopBtn) {
            w = 0;
        } else {
            handleColorSelection((Button)e.getSource());
        }
        repaint();
    }
    
    private void startAllThreads() {
        new Thread1(this);
        new Thread2(this);
        new Thread3(this);
        new Thread4(this);
        new Thread5(this);
        new Thread6(this);
        new Thread7(this);
        new Thread8(this);
        new Thread9(this);
    }
    
    private void handleColorSelection(Button btn) {
        switch(btn.getLabel()) {
            case "RED": c2 = Color.RED; break;
            case "GREEN": c2 = Color.GREEN; break;
            case "BLUE": c2 = Color.BLUE; break;
            case "PINK": c2 = Color.PINK; break;
            case "ORANGE": c2 = Color.ORANGE; break;
            case "YELLOW": c2 = Color.YELLOW; break;
            case "MAGENTA": c2 = Color.MAGENTA; break;
            case "BLACK": c2 = Color.BLACK; break;
        }
        z2 = c2.getRGB();
    }

    public static void main(String[] args) {
        new Game();
    }
}

// Thread Classes (implementations remain same as before)
class Thread1 extends Thread {
    Game ball;
    Thread1(Game ball) { this.ball = ball; start(); }
    public void run() {
        while(ball.w == 1) {
            // Movement logic
            if(ball.x1 >= 495) ball.x1 = 0;
            if(ball.x2 >= 495) ball.x2 = 20;
            if(ball.y1 >= 390) ball.y1 = 30;
            if(ball.y2 >= 395) ball.y2 = 0;
            else {
                ball.x1 += 10; ball.x2 += 5;
                ball.y1 += 4; ball.y2 += 3;
            }
            ball.repaint();
            try { Thread.sleep(50); } catch(Exception e) {}
        }
    }
}

class Thread2 extends Thread {
    Game ball;
    Thread2(Game ball) { this.ball = ball; start(); }
    public void run() {
        while(ball.w == 1) {
            ball.cl = Color.RED;
            ball.repaint();
            try { Thread.sleep(50); } catch(Exception e) {}
        }
    }
}

// Thread3 through Thread9 would follow same pattern with different colors
// (Color.GREEN, Color.BLUE, etc. as per your original code)