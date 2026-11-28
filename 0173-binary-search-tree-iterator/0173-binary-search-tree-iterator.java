
class BSTIterator {
    int index ;
    List<Integer>list;
    public BSTIterator(TreeNode root) {
        index = -1;
        list = new ArrayList<>();
        inorder(root);
    }
    private void inorder(TreeNode root){
        if(root==null){
            return ;
        }
        inorder(root.left);
        list.add(root.val);
        inorder(root.right);
    }
    public int next(){
       return list.get(++index);
    }
    
    public boolean hasNext() {
      return index<list.size()-1;
    }
}
