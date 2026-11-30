public class TreeNode {
    private int question = -1;
    private String answer;
    private TreeNode yes;
    private TreeNode no;

    public TreeNode(String answer) {
        this.answer = answer;
    }

    public TreeNode(int question, TreeNode yes, TreeNode no) {
        this.question = question;
        this.yes = yes;
        this.no = no;
    }

    public int getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public TreeNode getYes() {
        return yes;
    }

    public TreeNode getNo() {
        return no;
    }
}
