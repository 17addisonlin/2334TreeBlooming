import java.awt.*;
import java.util.Random;
import javax.swing.*;

/**
 * This is for extra credit project, throughtout this code you will see many comments/javadoc, 
 * this is for me to practice documenting code and have that good habit.
 *
 * This program have a recursive fractal tree generator, 
 * as user slides and input angle a tree will be generated
 * based on user perfences.
 *
 * @author Addison Lin
 * @version 99.334
 */

public class FractalTreeGenerator extends JFrame {
    /**
     * Here Builds the main window, drawing panel, input controls, and generate button.
     * Also add try catch so user dont input dumb number ;)
     */
    public FractalTreeGenerator() {
        super("Recursive Fractal Tree Generator");

        TreePanel treePanel = new TreePanel();

        JSlider depthSlider = new JSlider(1, 12, 9);
        depthSlider.setMajorTickSpacing(1);
        depthSlider.setPaintTicks(true);
        depthSlider.setPaintLabels(true);

        JTextField angleInput = new JTextField("25", 4);
        JLabel angleMessage = new JLabel("0-45 only");

        JButton generateButton = new JButton("Generate New Tree");
        generateButton.addActionListener(event -> {
            try {
                int enteredAngle = Integer.parseInt(angleInput.getText());

                if (enteredAngle < 0 || enteredAngle > 45) {
                    angleMessage.setText("Please enter 0-45 only");
                    return;
                }

                angleMessage.setText("0-45 only"); // as paper says 0-45, but I am sure angle can go as far as 359.
                treePanel.setDepth(depthSlider.getValue());
                treePanel.setAngle(enteredAngle);
                treePanel.generateNewTree();
            } catch (NumberFormatException exception) {
                angleMessage.setText("Please enter a number");
            }
        });

        JPanel controls = new JPanel();
        controls.add(new JLabel("Depth:"));
        controls.add(depthSlider);
        controls.add(new JLabel("Angle:"));
        controls.add(angleInput);
        controls.add(angleMessage);
        controls.add(generateButton);

        add(treePanel, BorderLayout.CENTER);
        add(controls, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * This one is new to me, as API of Swing says to use for starts the fractal tree generator program.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FractalTreeGenerator().setVisible(true));
    }
}

/**
 * Here is the drawing panel that displays the recursive fractal tree.
 */
class TreePanel extends JPanel {
    private int depth = 9;
    private int rotationAngle = 25;
    private Random random = new Random();

    public TreePanel() {
        setPreferredSize(new Dimension(900, 650));
        setBackground(new Color(235, 248, 255));
    }

    /**
     * @param depth number of recursive levels to draw
     */
    public void setDepth(int depth) {
        this.depth = depth;
    }

    /**
     * Sets the base branch rotation angle. I assume 0-45 but 360 is possible..
     */
    public void setAngle(int angle) {
        rotationAngle = angle;
    }

    /**
     * Creates a new random tree and redraws the panel.
     */
    public void generateNewTree() {
        random = new Random();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int startX = getWidth() / 2;
        int startY = getHeight() - 30;

        drawTree(g, startX, startY, 90, depth);
    }

    /**
     * Recursively draws a branch and then draws two smaller sub-branches.
     *
     * @param g graphics object used for drawing
     * @param x1 starting x-coordinate of the branch
     * @param y1 starting y-coordinate of the branch
     * @param angle current branch angle in degrees
     * @param depth remaining recursion depth
     */
    public void drawTree(Graphics g, int x1, int y1, double angle, int depth) {
        if (depth <= 0) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        double lengthReduction = 0.70 + random.nextDouble() * 0.10;
        double length = (getHeight() / 4.0) * Math.pow(lengthReduction, this.depth - depth);

        double radians = Math.toRadians(angle);
        int x2 = x1 + (int) (Math.cos(radians) * length);
        int y2 = y1 - (int) (Math.sin(radians) * length);

        g2.setColor(new Color(92, 57, 31));
        g2.setStroke(new BasicStroke(Math.max(1, depth / 2)));
        g2.drawLine(x1, y1, x2, y2);

        double randomAngleChange = rotationAngle + random.nextDouble() * 12 - 6;
        drawTree(g, x2, y2, angle - randomAngleChange, depth - 1);
        drawTree(g, x2, y2, angle + randomAngleChange, depth - 1);
    }
}
