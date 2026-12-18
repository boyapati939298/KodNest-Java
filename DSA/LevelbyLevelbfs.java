import java.util.*;

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int value) {
        data = value;
        left = null;
        right = null;
    }
}

public class LevelbyLevelbfs {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        TreeNode[] nodes = new TreeNode[n];
        int[] leftIds = new int[n];
        int[] rightIds = new int[n];
        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            leftIds[i] = scanner.nextInt();
            rightIds[i] = scanner.nextInt();
            nodes[i] = new TreeNode(value);
        }
        for (int i = 0; i < n; i++) {
            if (leftIds[i] != -1) {
                nodes[i].left = nodes[leftIds[i]];
            }
            if (rightIds[i] != -1) {
                nodes[i].right = nodes[rightIds[i]];
            }
        }
        TreeNode root = null;
        if (n > 0) {
            root = nodes[0];
        }

        if (root == null) {
            System.out.println("Levels: EMPTY");
        } else {
            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);
            int level = 1;

            while (!queue.isEmpty()) {
                int levelSize = queue.size();
                System.out.print("Level " + level + ":");

                for (int i = 0; i < levelSize; i++) {
                    TreeNode curr = queue.poll();
                    System.out.print(" " + curr.data);

                    if (curr.left != null) {
                        queue.offer(curr.left);
                    }
                    if (curr.right != null) {
                        queue.offer(curr.right);
                    }
                }

                System.out.println();
                level++;
            }
        }

        scanner.close();
    }
}