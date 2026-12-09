/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node parent;
};
*/

class Solution {
    public Node lowestCommonAncestor(Node p, Node q) {
        //keep track of lowest parent node.
        //since this is a binary tree and the we know the parents lets use a set to seeif there is a clash of parents
        //return the first node when there is a clash since this is a niasry tree


        HashSet<Integer> set= new HashSet<>();

        while(p!=null)
        {
            set.add(p.val);
            p=p.parent;
        }

        while(q!=null){
            if(!set.add(q.val)){
                return q;
            }
            q=q.parent;
        }
        return null;
    }
}