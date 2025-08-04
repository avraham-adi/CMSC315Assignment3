/*
 * Author: Adi Avraham
 * Project: Programming Project 3
 * Date: February 18th, 2025
 * Description: This class does a lot. It defines a BinaryTree, parses Strings, generates ArrayLists, and checks if the tree is balanced and a BST. 
 * Additionally it has some methods which help with printing the tree in an indented form.  ds
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BinaryTree {

    private final Node root;
    private final String input;
    private int position;

    // Node class for the tree to use
    private static class Node {

        final int value;
        final Node left;
        final Node right;

        Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    // Constructor that accepts a preorder representation of a binary tree.
    // Also throws a TreeSyntaxException if the input is not valid.

    public BinaryTree(String in) throws TreeSyntaxException {

        this.input = in;
        this.position = 0;

        root = parse();
        skipWhitespace();

        if (hasMore()) {

            throw new TreeSyntaxException("Extra Characters at the End");

        }

    }

    // Constructor that accepts an ArrayList of integers and builds a balanced BST.
    public BinaryTree(ArrayList<Integer> values) {

        this.input = "";

        // Sorts the ArrayList in ascending order of the integers.
        Collections.sort(values);

        // Builds a balanced BST from the sorted values.
        root = buildBalancedTree(values, 0, values.size() - 1);

    }

    /*
     * !! Methods relating to parsing the tree from a string input !!
     */

    // Parses the tree and returns the root node
    private Node parse() throws TreeSyntaxException {

        // Check if the input is empty or if does not start with (
        if (input.isEmpty()) {

            throw new TreeSyntaxException("Empty input");

        } else if (input.charAt(position) != '(') {

            throw new TreeSyntaxException("Missing left (");

        }

        // Parse the tree recursively.
        Node root = parseTree();

        // Return the root node
        return root;

    }

    // Skips any whitespace characters and moves position forward.
    private void skipWhitespace() {

        while (hasMore() && Character.isWhitespace(input.charAt(position))) {

            position++;

        }

    }

    // Returns a boolean value if there are more characters left to parse.
    private boolean hasMore() {

        return position < input.length();

    }

    // Method to parse a tree.
    private Node parseTree() throws TreeSyntaxException {

        // Skip any whitespace characters before the input that we want.
        skipWhitespace();

        // Check for an empty input and throw a TreeSyntaxException error if it is.
        if (!hasMore()) {

            throw new TreeSyntaxException("Input is empty.");

        }

        // Get the current character at the position.
        char current = input.charAt(position);

        // If the current character is a *, that means the first item of the tree is
        // null.
        // Return null after eating that character.
        if (current == '*') {

            position++;
            return null;

        }

        // Check to see if the first character is *not* a (, and throw an error if it
        // isn't.
        if (current != '(') {

            throw new TreeSyntaxException("Missing left (");

        }

        // Move the position forward by 1 and skip any whitespace.
        position++;
        skipWhitespace();

        // Check if the upcoming value is negative and mark it in the number string if
        // it is.
        String numStr = "";
        if (hasMore() && input.charAt(position) == '-') {

            numStr += "-";
            position++;

        }

        // Read the integer value and add it to the number string until we encounter
        // something that isnt an Integer.
        while (hasMore() && Character.isDigit(input.charAt(position))) {

            numStr += input.charAt(position);
            position++;

        }

        // Check to make sure that numStr isn't empty or just a negative sign.
        if (numStr.equals("") || numStr.equals("-")) {

            throw new TreeSyntaxException("Data is not an integer.");

        }

        // Parse the integer value from the number string.
        int value;

        try {

            value = Integer.parseInt(numStr);

        } catch (NumberFormatException e) {

            throw new TreeSyntaxException("Data is not an integer.");

        }

        skipWhitespace();

        // Parse the left subtree recursively until we see the first set of null values.
        Node left = parseTree();
        skipWhitespace();

        // Parse the right subtree recursively until we see the first set of null
        // values.
        Node right = parseTree();
        skipWhitespace();

        // Checks for a missing ) and throws an error if it is missing.
        if (!hasMore() || input.charAt(position) != ')') {

            throw new TreeSyntaxException("Missing right )");

        }

        // Move the position forward by 1 to remove the ) and return the new node.
        position++;

        return new Node(value, left, right);

    }

    // Recursively builds a balanced BST from the sorted values using values greater
    // than the midpoint as the right, and lesser than the midpoint as the left.
    private Node buildBalancedTree(List<Integer> sorted, int low, int high) {

        // If the low index is greater than the high index, return null because
        // something is wrong.
        if (low > high) {

            return null;

        }

        // Calculate the middle index.
        int mid = (low + high) / 2;

        // Recursively build the left and right subtrees.
        Node left = buildBalancedTree(sorted, low, mid - 1);
        Node right = buildBalancedTree(sorted, mid + 1, high);

        // Return the new node with the middle value and the left and right subtrees.
        return new Node(sorted.get(mid), left, right);

    }

    /*
     * !! Methods relating to printing the tree !!
     */

    // Returns a string of the tree values in indented form.
    public String toIndentedString() {

        // Generate a string builder and call the recursive method to build the string.
        StringBuilder sb = new StringBuilder();
        printIndented(root, 0, sb);
        return sb.toString();

    }

    // Recursive method to build the indented string.
    private void printIndented(Node node, int level, StringBuilder sb) {

        // Checks for an empty node and returns null if it is.
        if (node == null) {

            return;

        }

        // Print the indents of four spaces for each level of the tree.
        for (int i = 0; i < level; i++) {

            sb.append("    ");

        }

        // Add the value we are currently on and a new line, then recursively call the
        // function for the left and right.
        sb.append(node.value).append("\n");
        printIndented(node.left, level + 1, sb);
        printIndented(node.right, level + 1, sb);

    }

    /*
     * !! Methods relating to traversing the tree and getting the values into an
     * ArrayList !!
     */

    // Creates a list of values from the tree in an inorder traversal.
    private void inorderTraversal(Node node, List<Integer> values) {

        // Checks for an empty node and returns null if it is.
        if (node == null) {

            return;

        }

        // Recursively calls the function for the left side, adds the current value,
        // then
        // recursively calls the function for the right side.
        inorderTraversal(node.left, values);
        values.add(node.value);
        inorderTraversal(node.right, values);

    }

    // Returns an ArrayList of the tree's values in an inorder traversal order.
    public ArrayList<Integer> getValues() {

        // Create a new ArrayList and call the recursive function to build the list.
        ArrayList<Integer> values = new ArrayList<>();
        inorderTraversal(root, values);
        return values;

    }

    /*
     * !! Methods relating to getting the height of the tree !!
     */

    // Returns the height of the tree.
    public int height() {

        return heightSlave(root);

    }

    // Does the work.
    private int heightSlave(Node node) {

        // Checks for an empty node and returns -1 if it is.
        if (node == null) {

            return -1;

        }

        // Recursively calls the function for the left and right subtrees, returning the
        // max height + 1.
        return Math.max(heightSlave(node.left), heightSlave(node.right)) + 1;

    }

    /*
     * !! Methods relating to checking if the tree is balanced and if it is a BST !!
     */

    // Returns true if tree is balanced, false if it is not.
    public boolean isBalanced() {

        return checkBalance(root) != -2;

    }

    // Checks for tree balance and returns -1 if it is not balanced.
    private int checkBalance(Node node) {

        if (node == null) {

            return -1;

        }

        // Recursively checks the left subtree, checking for imbalance down the
        // pipeline.
        int leftHeight = checkBalance(node.left);
        if (leftHeight == -2) {

            return -2;

        }

        // Recursively checks the right subtree, checking for imbalance down the
        // pipeline.
        int rightHeight = checkBalance(node.right);
        if (rightHeight == -2) {

            return -2;

        }

        // Checks for a height difference greater than 1 and returns -1 if it is.
        if (Math.abs(leftHeight - rightHeight) > 1) {

            return -2;

        }

        // Returns the height of the current node.
        return Math.max(leftHeight, rightHeight) + 1;

    }

    // Returns true if the tree satisfies the binary search tree requirements.
    public boolean isBST() {

        return isBSTSlave(root, null, null);

    }

    // Does the work.
    private boolean isBSTSlave(Node node, Integer min, Integer max) {

        // Checks for an empty node and returns true if it is.
        if (node == null) {

            return true;

        }

        // Checks for a value outside of the min and max range and returns false if it
        // is.
        if ((min != null && node.value <= min) || (max != null && node.value >= max)) {

            return false;

        }

        // Recursively calls the function for the left and right subtrees, checking for
        // min and max values.
        return isBSTSlave(node.left, min, node.value) && isBSTSlave(node.right, node.value, max);

    }

}