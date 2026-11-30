import java.util.ArrayList;

public class DecisionTree {
    private String[] questions = {"Need a piano?", "Choir room open?", "Recording a crowd?"};
    private String[] spots = {"Choir room", "Piano lab", "Courtyard", "Sound booth"};
    private TreeNode root;

    public DecisionTree() {
        // Each row has three answers, followed by the recording spot.
        String[][] data = {
            {"yes", "yes", "yes", "Choir room"},
            {"yes", "yes", "no",  "Choir room"},
            {"yes", "no",  "yes", "Piano lab"},
            {"yes", "no",  "no",  "Piano lab"},
            {"no",  "yes", "yes", "Courtyard"},
            {"no",  "yes", "no",  "Sound booth"},
            {"no",  "no",  "yes", "Courtyard"},
            {"no",  "no",  "no",  "Sound booth"}
        };
        ArrayList<String[]> rows = new ArrayList<String[]>();
        for (String[] row : data) {
            rows.add(row);
        }
        root = buildTree(rows);
    }

    private ArrayList<String[]> matchingRows(ArrayList<String[]> rows, int column, String value) {
        ArrayList<String[]> matches = new ArrayList<String[]>();
        for (String[] row : rows) {
            if (row[column].equals(value)) {
                matches.add(row);
            }
        }
        return matches;
    }

    private double entropy(ArrayList<String[]> rows) {
        double total = 0;
        for (String spot : spots) {
            int count = matchingRows(rows, 3, spot).size();
            if (count > 0) {
                double chance = (double) count / rows.size();
                total -= chance * Math.log(chance) / Math.log(2);
            }
        }
        return total;
    }

    private TreeNode buildTree(ArrayList<String[]> rows) {
        if (entropy(rows) == 0) {
            return new TreeNode(rows.get(0)[3]);
        }

        // Choose the question that leaves the least uncertainty in the two groups.
        int bestQuestion = -1;
        double lowest = Double.MAX_VALUE;
        for (int q = 0; q < questions.length; q++) {
            ArrayList<String[]> yes = matchingRows(rows, q, "yes");
            ArrayList<String[]> no = matchingRows(rows, q, "no");
            if (yes.size() > 0 && no.size() > 0) {
                double score = (yes.size() * entropy(yes) + no.size() * entropy(no)) / rows.size();
                if (score < lowest) {
                    lowest = score;
                    bestQuestion = q;
                }
            }
        }
        if (bestQuestion == -1) {
            String bestSpot = spots[0];
            int most = 0;
            for (String spot : spots) {
                int count = matchingRows(rows, 3, spot).size();
                if (count > most) {
                    most = count;
                    bestSpot = spot;
                }
            }
            return new TreeNode(bestSpot);
        }
        TreeNode yes = buildTree(matchingRows(rows, bestQuestion, "yes"));
        TreeNode no = buildTree(matchingRows(rows, bestQuestion, "no"));
        return new TreeNode(bestQuestion, yes, no);
    }

    public String predict(String[] inputs) {
        TreeNode node = root;
        while (node.getQuestion() != -1) {
            if (inputs[node.getQuestion()].equals("yes")) {
                node = node.getYes();
            } else {
                node = node.getNo();
            }
        }
        return node.getAnswer();
    }

    public TreeNode getRoot() {
        return root;
    }

    public String getQuestion(int index) {
        return questions[index];
    }
}
