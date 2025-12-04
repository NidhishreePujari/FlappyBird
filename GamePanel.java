import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    // Bird properties
    int birdX = 100;
    int birdY = 250;
    int birdWidth = 30;
    int birdHeight = 30;
    double velocity = 0;
    double gravity = 0.5;
    double jump = -8;
    Image birdImage;

    // Pipes
    ArrayList<Rectangle> pipes = new ArrayList<>();
    Random rand = new Random();

    int pipeWidth = 60;
    int pipeGap = 150;
    int pipeSpeed = 3;

    // Game State
    boolean gameOver = false;
    int score = 0;

    Timer timer;

    public GamePanel() {
        setBackground(Color.cyan);
        addKeyListener(this);
        setFocusable(true);
        birdImage = new ImageIcon("Bird.png").getImage();

        timer = new Timer(20, this); // 50 FPS
        timer.start();

        addPipe(true);
        addPipe(true);
        addPipe(true);
        addPipe(true);
    }

    // Add pipes
    public void addPipe(boolean start) {
        int height = 50 + rand.nextInt(250);

        if (start) {
            pipes.add(new Rectangle(400 + pipes.size() * 200, 0, pipeWidth, height));
            pipes.add(new Rectangle(400 + pipes.size() * 200, height + pipeGap, pipeWidth, 600 - height - pipeGap));
        } else {
            pipes.add(new Rectangle(pipes.get(pipes.size() - 1).x + 200, 0, pipeWidth, height));
            pipes.add(new Rectangle(pipes.get(pipes.size() - 1).x, height + pipeGap, pipeWidth, 600 - height - pipeGap));
        }
    }

    // Reset game
    public void resetGame() {
        birdY = 250;
        velocity = 0;
        pipes.clear();
        score = 0;
        gameOver = false;

        addPipe(true);
        addPipe(true);
        addPipe(true);
        addPipe(true);

        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Bird
        g.drawImage(birdImage, birdX, birdY, birdWidth, birdHeight, null);


        // Pipes
        g.setColor(Color.green.darker());
        for (Rectangle pipe : pipes) {
            g.fillRect(pipe.x, pipe.y, pipe.width, pipe.height);
        }

        // Score
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.drawString("Score: " + score, 20, 40);

        // Game Over
        if (gameOver) {
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 80, 300);

            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press SPACE to restart", 100, 350);
        }
    }

    // Game Loop
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {

            velocity += gravity;
            birdY += velocity;

            // Move pipes
            for (int i = 0; i < pipes.size(); i++) {
                Rectangle pipe = pipes.get(i);
                pipe.x -= pipeSpeed;

                // Scoring
                if (pipe.x + pipeWidth == birdX) {
                    score++;
                }
            }

            // Add new pipes when old ones go off-screen
            if (pipes.get(0).x < -pipeWidth) {
                pipes.remove(0);
                pipes.remove(0);
                addPipe(false);
            }

            // Collision detection
            for (Rectangle pipe : pipes) {
                if (pipe.intersects(new Rectangle(birdX, birdY, birdWidth, birdHeight))) {
                    gameOver = true;
                    timer.stop();
                }
            }

            // Floor or ceiling hit
            if (birdY > 600 - birdHeight || birdY < 0) {
                gameOver = true;
                timer.stop();
            }
        }

        repaint();
    }

    // Controls
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_SPACE) {
            if (gameOver) {
                resetGame();
            } else {
                velocity = jump;
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
}

