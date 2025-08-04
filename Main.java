/*
 * Author: Adi Avraham
 * Project: Programming Project 3
 * Date: February 18th, 2025
 * Description: This main class handles user input and output, creating BinaryTree objects and checking if they are balanced or a binary search tree.
 */

 import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        boolean cont = true;

        while (cont) {

            // Collect user input
            System.out.print("Enter a binary tree: ");
            String tree = scanner.nextLine();

            // Create a BinaryTree object
            BinaryTree binaryTree = null;

            // Create a new BinaryTree object
            try {

                binaryTree = new BinaryTree(tree);

            } catch (TreeSyntaxException e) {

                System.out.println(e.getMessage());
                // AQsks for input again cause error :(
                continue;

            }

            System.out.println(binaryTree.toIndentedString());

            // Check if the tree balanced

            boolean isBalanced = binaryTree.isBalanced();
            boolean isBST = binaryTree.isBST();

            if (isBalanced && isBST) {

                System.out.println("It is a balanced binary search tree");

            } else if (isBST) {

                System.out.println("It is a binary search tree but it is not balanced");

                // Create a balanced BST from the tree’s values.
                ArrayList<Integer> values = binaryTree.getValues();

                // Ensure values are sorted.
                Collections.sort(values);

                BinaryTree balancedTree = new BinaryTree(values);

                System.out.println(balancedTree.toIndentedString());
                System.out.println("Original tree has height " + binaryTree.height());
                System.out.println("Balanced tree has height " + balancedTree.height());

            } else {

                System.out.println("It is not a binary search tree");

                // Even if the tree is not a BST, create a BST from its values because rubric
                // said to do so.
                ArrayList<Integer> values = binaryTree.getValues();

                // Ensure values are sorted.
                Collections.sort(values);

                BinaryTree balancedTree = new BinaryTree(values);

                System.out.println(balancedTree.toIndentedString());
                System.out.println("Original tree has height " + binaryTree.height());
                System.out.println("Balanced tree has height " + balancedTree.height());

            }

            // Collects response to continue or close.

            System.out.print("More trees? Y or N: ");
            String response = scanner.nextLine().trim().toUpperCase();
            if (response.equals("N")) {

                cont = false;

            }

        }

        scanner.close();

    }

}
