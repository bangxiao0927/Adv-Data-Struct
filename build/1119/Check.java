import java.awt.image.BufferedImage;

public class Check {
    public static void main(String[] args) {
        DecisionTree tree = new DecisionTree();
        String[] choices = {"yes", "no"};
        String[] expected = {"Choir room", "Choir room", "Piano lab", "Piano lab", "Courtyard", "Sound booth", "Courtyard", "Sound booth"};
        int i = 0;
        for (String piano : choices) {
            for (String choir : choices) {
                for (String crowd : choices) {
                    String actual = tree.predict(new String[]{piano, choir, crowd});
                    if (!actual.equals(expected[i])) throw new AssertionError(actual);
                    i++;
                }
            }
        }
        Screen panel = new Screen();
        panel.setSize(panel.getPreferredSize());
        panel.doLayout();
        panel.paint(new BufferedImage(920, 460, BufferedImage.TYPE_INT_RGB).getGraphics());
        System.out.println("All 8 predictions passed; panel painted offscreen.");
    }
}
