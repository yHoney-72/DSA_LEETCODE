class Solution {
    public TreeNode canMerge(List<TreeNode> trees) {
     HashMap<Integer,TreeNode>map = new HashMap<>();
     Set<Integer>set = new HashSet<>();
     for(TreeNode tree : trees){
        map.put(tree.val,tree);
        if(tree.left!=null){
            set.add(tree.left.val);
        }
        if(tree.right!=null){
            set.add(tree.right.val);
        }
     }
      TreeNode root = null ;
      for(TreeNode node:trees){
        if(!set.contains(node.val)){
            root = map.get(node.val);
            map.remove(node.val);
            break ;
        }
      }
      if(root==null){
        return null;
      }
       canMerge(root,map);
      
      if(map.size()!=0){
        return null;
      }
        if(isValidBst(root,Long.MIN_VALUE, Long.MAX_VALUE)){
            return root;
        }
        return null;
    }
    private TreeNode canMerge(TreeNode root, HashMap<Integer,TreeNode>map){
        if(root==null){
            return null;
        }
         if(root.left!=null){
        if(map.containsKey(root.left.val)){
            TreeNode leftTree = map.get(root.left.val);
            map.remove(root.left.val);
            root.left = leftTree;
        }
      }
      if(root.right!=null){
        if(map.containsKey(root.right.val)){
            TreeNode rightTree = map.get(root.right.val);
            map.remove(root.right.val);
            root.right = rightTree;
        }
      }
        canMerge(root.left,map);
        canMerge(root.right,map);
        return root;
    }
    private boolean isValidBst(TreeNode root,long min, long max){
        if(root==null){
            return true;
        }
        if(root.val<=min||root.val>=max){
            return false;
        }
        return isValidBst(root.left,min,root.val)&& isValidBst(root.right,root.val,max);
    }
}