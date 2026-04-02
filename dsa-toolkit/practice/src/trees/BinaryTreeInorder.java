package trees;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class BinaryTreeInorder {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<Integer> inorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }

    private static void inorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inorderHelper(node.left, result);
        result.add(node.val);
        inorderHelper(node.right, result);
    }

    public static List<Integer> inorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        TreeNode current = root;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            result.add(current.val);
            current = current.right;
        }
        return result;
    }

    private static TreeNode buildSampleTree() {
        //       1
        //      / \
        //     2   3
        //    / \   \
        //   4   5   6
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = buildSampleTree();

        // Test 1: Recursive inorder
        List<Integer> result1 = inorderRecursive(root);
        System.out.println("Recursive: " + result1 + " (expected [4, 2, 5, 1, 3, 6])");

        // Test 2: Iterative inorder
        List<Integer> result2 = inorderIterative(root);
        System.out.println("Iterative: " + result2 + " (expected [4, 2, 5, 1, 3, 6])");

        // Test 3: Empty tree
        List<Integer> result3 = inorderRecursive(null);
        System.out.println("Empty tree: " + result3 + " (expected [])");

        // Test 4: Single node
        List<Integer> result4 = inorderRecursive(new TreeNode(42));
        System.out.println("Single node: " + result4 + " (expected [42])");
    }
}
