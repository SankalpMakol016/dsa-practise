/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int sumNumbers(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        path(root, 0, list);
        int result =0;
        for(int i=0;i<list.size();i++){
            result= result+list.get(i);
        }
        return result;

    }
    void path (TreeNode root , int num , List list){
        if(root==null) return ;
        num = num*10+root.val;
        if(root.left==null && root.right==null){
            list.add(num);
        }
        path(root.left, num, list);
        path(root.right,num,list);
    }
}