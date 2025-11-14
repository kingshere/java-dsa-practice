// Tree Traversals

import java.io.*;
import java.util.*;

/*
Input format (single line):
Level-order array with commas and optional spaces, use "null" for missing nodes.
Examples:
[1,2,3,null,4,5]
[10, 5, 15, 3, null, 12, 20]

Output (each traversal on its own line):
Recursive Preorder:
Recursive Inorder:
Recursive Postorder:
Iterative Preorder:
Iterative Inorder:
Iterative Postorder:
Level Order:
*/
public class Solution {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    // Build binary tree from level-order tokens. "null" denotes missing node.
    public static TreeNode buildTree(String line) {
        if (line == null) return null;
        // remove surrounding brackets if present
        line = line.trim();
        if (line.startsWith("[")) line = line.substring(1);
        if (line.endsWith("]")) line = line.substring(0, line.length()-1);
        // split by comma
        String[] parts = line.split("\\s*,\\s*");
        List<String> toks = new ArrayList<>();
        for (String p : parts) {
            if (!p.trim().isEmpty()) toks.add(p.trim());
        }
        if (toks.isEmpty()) return null;
        // first token
        if (toks.get(0).equalsIgnoreCase("null")) return null;
        TreeNode root;
        try {
            root = new TreeNode(Integer.parseInt(toks.get(0)));
        } catch (NumberFormatException e) {
            // invalid number
            return null;
        }
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        int idx = 1;
        while (!q.isEmpty() && idx < toks.size()) {
            TreeNode cur = q.poll();
            // left
            if (idx < toks.size()) {
                String t = toks.get(idx++);
                if (!t.equalsIgnoreCase("null")) {
                    TreeNode left = new TreeNode(Integer.parseInt(t));
                    cur.left = left;
                    q.add(left);
                }
            }
            // right
            if (idx < toks.size()) {
                String t = toks.get(idx++);
                if (!t.equalsIgnoreCase("null")) {
                    TreeNode right = new TreeNode(Integer.parseInt(t));
                    cur.right = right;
                    q.add(right);
                }
            }
        }
        return root;
    }

    // ---------- Recursive traversals ----------
    public static void recPre(TreeNode node, List<Integer> out) {
        if (node == null) return;
        out.add(node.val);
        recPre(node.left, out);
        recPre(node.right, out);
    }
    public static void recIn(TreeNode node, List<Integer> out) {
        if (node == null) return;
        recIn(node.left, out);
        out.add(node.val);
        recIn(node.right, out);
    }
    public static void recPost(TreeNode node, List<Integer> out) {
        if (node == null) return;
        recPost(node.left, out);
        recPost(node.right, out);
        out.add(node.val);
    }

    // ---------- Iterative traversals ----------
    public static List<Integer> iterPre(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Deque<TreeNode> st = new ArrayDeque<>();
        st.push(root);
        while (!st.isEmpty()) {
            TreeNode cur = st.pop();
            res.add(cur.val);
            // push right first so left is processed first
            if (cur.right != null) st.push(cur.right);
            if (cur.left != null) st.push(cur.left);
        }
        return res;
    }

    public static List<Integer> iterIn(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();
            res.add(cur.val);
            cur = cur.right;
        }
        return res;
    }

    public static List<Integer> iterPost(TreeNode root) {
        // Using one stack with previous pointer
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode prev = null;
        st.push(root);
        while (!st.isEmpty()) {
            TreeNode curr = st.peek();
            // go down the tree
            if (prev == null || prev.left == curr || prev.right == curr) {
                if (curr.left != null) st.push(curr.left);
                else if (curr.right != null) st.push(curr.right);
            }
            // coming up from left
            else if (curr.left == prev) {
                if (curr.right != null) st.push(curr.right);
            }
            // coming up from right
            else {
                res.add(curr.val);
                st.pop();
            }
            prev = curr;
        }
        return res;
    }

    // Level-order traversal
    public static List<Integer> levelOrder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            TreeNode cur = q.poll();
            res.add(cur.val);
            if (cur.left != null) q.add(cur.left);
            if (cur.right != null) q.add(cur.right);
        }
        return res;
    }

    // helper to print list space-separated
    public static void printList(List<Integer> lst) {
        if (lst == null || lst.isEmpty()) { System.out.println(); return; }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lst.size(); i++) {
            if (i > 0) sb.append(" ");
            sb.append(lst.get(i));
        }
        System.out.println(sb.toString());
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine(); // example: [1,2,3,null,4,5]
        TreeNode root = buildTree(line);

        // recursive traversals
        List<Integer> rpre = new ArrayList<>(), rin = new ArrayList<>(), rpost = new ArrayList<>();
        recPre(root, rpre);
        recIn(root, rin);
        recPost(root, rpost);

        // iterative traversals & level order
        List<Integer> ipre = iterPre(root);
        List<Integer> iin  = iterIn(root);
        List<Integer> ipost = iterPost(root);
        List<Integer> level = levelOrder(root);

        // Print outputs (each traversal on its own line)
        // Labels are optional, here we print only the sequence (you can add labels if you want)
        printList(rpre);   // Recursive Preorder
        printList(rin);    // Recursive Inorder
        printList(rpost);  // Recursive Postorder
        printList(ipre);   // Iterative Preorder
        printList(iin);    // Iterative Inorder
        printList(ipost);  // Iterative Postorder
        printList(level);  // Level-order (BFS)
    }
}
