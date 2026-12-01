package GameProject.res.ai;

public class Node {
    Node parent;
    public int col;
    public int row;
    int gCost;
    int hCost;
    int fcost;
    boolean solid;
    boolean open;
    boolean checked;
    public Node(int col,int r){
        this.col=col;
       this.row=row; 
    }
}
