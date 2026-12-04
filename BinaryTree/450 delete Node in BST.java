// good question for practice ....specialy 2 child case

class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root ==  null){
            return root;
        }
        if(key <root.val){
            root.left = deleteNode(root.left,key);
        }else if(key>root.val){
            root.right = deleteNode(root.right,key);
        }else{
            if(root.left == null && root.right == null){
                return null;
            }
           // single child
           if(root.left == null){
            return root.right;
           }else if(root.right == null){
            return root.left;
           }else{
            TreeNode  node = findpredecessor(root.left);
            root.val = node.val;
            root.left = deleteNode(root.left,node.val);

           }
        }
      return root;
        
    }
    public TreeNode findpredecessor(TreeNode node){
        while(node.right != null){
            node = node.right;
        }
        return node;
    }
}
