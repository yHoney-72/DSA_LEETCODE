/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
    StringBuilder sb = new StringBuilder();
        if(root==null){
            return "";
        }
        Queue<TreeNode>que = new LinkedList<>();
        que.offer(root);
        while(!que.isEmpty()){
            int size = que.size();
            for(int i=0;i<size;i++){
                TreeNode node = que.poll();
                if(node==null){
                    sb.append("null").append(",");
                    continue;
                }
                sb.append(node.val).append(",");
                que.offer(node.left);
                que.offer(node.right);
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data==null||data.isEmpty()){
            return null;
        }
        String nodes[]= data.split(",");
        int []arr = new int[nodes.length];
        for(int i =0;i<nodes.length;i++){
            if(nodes[i].equals("null")){
                arr[i] = -1001;
            }else{
                arr[i]= Integer.parseInt(nodes[i]);
            }
        }
        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode>que = new LinkedList<>();
        que.offer(root);
        int i =1;
        while(!que.isEmpty()&&i<arr.length){
            TreeNode curr = que.poll();
            if(i<arr.length&&arr[i]!=-1001){
                curr.left = new TreeNode(arr[i]);
                que.offer(curr.left);
            }else{
                curr.left =null;
            }
            i++;
            if(i<arr.length&&arr[i]!=-1001){
                curr.right = new TreeNode(arr[i]);
                que.offer(curr.right);
            }else{
                curr.right = null;
            }
            i++;
        }
       return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));