import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class Screen extends JPanel implements ActionListener {
    private DecisionTree tree = new DecisionTree();
    private JRadioButton[] yes = new JRadioButton[3];
    private JRadioButton[] no = new JRadioButton[3];
    private JLabel result = new JLabel("Answer all three questions to get a prediction.");

    public Screen() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(920, 460));

        JPanel controls = new JPanel(new BorderLayout());
        controls.setBorder(BorderFactory.createTitledBorder("School podcast recording spot predictor"));
        JPanel questions = new JPanel(new GridLayout(1, 3));
        for (int i = 0; i < 3; i++) {
            JPanel row = new JPanel();
            row.add(new JLabel(tree.getQuestion(i)));
            yes[i] = new JRadioButton("Yes");
            no[i] = new JRadioButton("No");
            ButtonGroup group = new ButtonGroup();
            group.add(yes[i]);
            group.add(no[i]);
            row.add(yes[i]);
            row.add(no[i]);
            questions.add(row);
        }
        controls.add(questions, BorderLayout.CENTER);
        JPanel output = new JPanel();
        JButton predict = new JButton("Predict spot");
        predict.addActionListener(this);
        output.add(predict);
        output.add(result);
        controls.add(output, BorderLayout.SOUTH);
        add(controls, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent event) {
        String[] inputs = new String[3];
        for (int i = 0; i < inputs.length; i++) {
            if (yes[i].isSelected()) {
                inputs[i] = "yes";
            } else if (no[i].isSelected()) {
                inputs[i] = "no";
            } else {
                result.setText("Please answer: " + tree.getQuestion(i));
                return;
            }
        }
        result.setText("Suggested recording spot: " + tree.predict(inputs));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawNode(g, tree.getRoot(), getWidth() / 2, 42, getWidth() / 4);
    }

    private void drawNode(Graphics g, TreeNode node, int x, int y, int spread) {
        String label;
        Color fill;
        if (node.getQuestion() == -1) {
            label = node.getAnswer();
            fill = new Color(221, 243, 224);
        } else {
            label = tree.getQuestion(node.getQuestion());
            fill = new Color(221, 235, 250);
            int childY = y + 110;
            drawBranch(g, x, y, x - spread, childY, "Yes");
            drawBranch(g, x, y, x + spread, childY, "No");
            drawNode(g, node.getYes(), x - spread, childY, spread / 2);
            drawNode(g, node.getNo(), x + spread, childY, spread / 2);
        }
        FontMetrics metrics = g.getFontMetrics();
        int width = metrics.stringWidth(label) + 28;
        g.setColor(fill);
        g.fillRoundRect(x - width / 2, y - 18, width, 36, 12, 12);
        g.setColor(Color.DARK_GRAY);
        g.drawRoundRect(x - width / 2, y - 18, width, 36, 12, 12);
        g.drawString(label, x - metrics.stringWidth(label) / 2, y + (metrics.getAscent() - metrics.getDescent()) / 2);
    }

    private void drawBranch(Graphics g, int x, int y, int childX, int childY, String label) {
        g.setColor(Color.DARK_GRAY);
        g.drawLine(x, y + 18, childX, childY - 18);
        int middleX = (x + childX) / 2;
        if (childX < x) {
            middleX -= g.getFontMetrics().stringWidth(label);
        }
        g.drawString(label, middleX, (y + childY) / 2 - 5);
    }
}
