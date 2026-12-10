/*
class Node {
    int data;
    Node left, right;

    Node(int item) {
        data = item;
        left = right = null;
    }
}
*/

class Solution {
    public Node sortedArrayToBST(int[] arr) {
       int n = arr.length;
       return convert(arr,0,n-1);
        
    }
     public Node convert(int [] arr,int lo , int hi){
         int mid = (lo + hi) / 2;
         if(lo>hi) return null;
         Node root = new Node(arr[mid]);
         root.left = convert(arr,lo,mid-1);
         root.right = convert(arr,mid+1,hi);
         return root;
     }
}