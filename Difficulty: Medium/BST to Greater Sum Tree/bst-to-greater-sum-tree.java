/* Structure of BST Node
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left = right = null;
    }
} */

class Solution {
    public void transformTree(Node root) {
        int sum = 0;
        ArrayList<Node> arr = new ArrayList<>();
        inOrder(root,arr);
        Collections.reverse(arr);
        
        for(int i =0 ; i < arr.size(); i++){
            int val = arr.get(i).data;
            arr.get(i).data = sum;
            sum += val;
        }
        
    
    }
    void inOrder(Node root, ArrayList<Node> arr){
        if(root == null) return ;
        inOrder(root.left,arr);
        arr.add(root);
        inOrder(root.right,arr);
    }
}