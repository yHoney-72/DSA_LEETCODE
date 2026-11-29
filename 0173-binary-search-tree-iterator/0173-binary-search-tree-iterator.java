class BSTIterator {
    Stack<TreeNode>stack;
    public BSTIterator(TreeNode root) {
        stack = new Stack<>();
        pushS(root);

    }
    private void pushS(TreeNode root){
        while(root!=null){
            stack.push(root);
            root = root.left;
        }
    }
    public int next(){
        TreeNode node = stack.pop();
        if(node.right!=null){
            pushS(node.right);
        }
        return node.val;
    }
    
    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
