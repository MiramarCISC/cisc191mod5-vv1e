package edu.sdccd.cisc191;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Module 5 Lab: Recursion + Algorithms
 * <p>
 * Reflection Questions:
 * 1. What is the base case for your recursive binary search?
 *   A: An empty list, or value is found.
 * 2. Why is recursion natural for the bracket tree?
 *   A: Recursion is natural, because you 'dive' into the tree, which is easier to do on repeat, than having
 *      to manually keep track of which elements you want to analyze eventually.
 * 3. Why might the iterative tile-counting method be safer on a very large map?
 *   A: Recursive tile-counting can trigger a stack overflow as more method calls are piled onto the stack.
 * 4. Which problems in this lab felt more natural with loops, and which felt more natural with recursion?
 *   A: Binary search felt more 'natural' with loops, while tile-counting and bracket-tree search
 */
public class GameAlgorithms {

    /**
     * Searches a sorted array of match IDs recursively.
     *
     * @param sortedMatchIds sorted in ascending order
     * @param target the match ID to find
     * @return index of target, or -1 if not found
     */
    public static int findMatchRecursive(int[] sortedMatchIds, int target) {
        return findMatchRecursiveHelper(sortedMatchIds, target, 0, sortedMatchIds.length-1);
    }

    /**
     * Helper method for recursive binary search.
     *
     * @param sortedMatchIds sorted in ascending order
     * @param target the match ID to find
     * @param low starting index of the current search range
     * @param high ending index of the current search range
     * @return index of target, or -1 if not found
     */
    private static int findMatchRecursiveHelper(int[] sortedMatchIds, int target, int low, int high) {
        if (low > high) return -1;

        int mid = (low + high) / 2;

        if (sortedMatchIds[mid] == target) {
            return mid;
        } else if (sortedMatchIds[mid] > target) {
            return findMatchRecursiveHelper(sortedMatchIds, target, low, --mid);
        } else {
            return findMatchRecursiveHelper(sortedMatchIds, target, ++mid, high);
        }
    }

    /**
     * Searches a sorted array of match IDs iteratively.
     *
     * @param sortedMatchIds sorted in ascending order
     * @param target the match ID to find
     * @return index of target, or -1 if not found
     */
    public static int findMatchIterative(int[] sortedMatchIds, int target) {
        int low = 0;
        int high = sortedMatchIds.length-1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if (sortedMatchIds[mid] == target) {
                return mid;
            } else if (sortedMatchIds[mid] > target) {
                high = --mid;
            } else {
                low = ++mid;
            }
        }

        return -1;
    }

    /**
     * Counts connected walkable tiles recursively.
     * Walkable tiles are represented by '.'.
     * Blocked tiles can be any other character.
     * <p>
     * This method should count the size of the connected region starting at (startRow, startCol).
     * Count only vertical and horizontal neighbors, not diagonals.
     *
     * @param map mutable map of tiles
     * @param startRow starting row
     * @param startCol starting column
     * @return number of connected walkable tiles
     */
    public static int countConnectedTilesRecursive(char[][] map, int startRow, int startCol) {
        return countConnectedTilesRecursiveHelper(map, startRow, startCol);
    }

    /**
     * Helper method for recursive tile counting.
     *
     * @param map mutable map of tiles
     * @param row current row
     * @param col current column
     * @return number of connected walkable tiles in current iteration
     */
    private static int countConnectedTilesRecursiveHelper(char[][] map, int row, int col) {
        if (isOutOfBounds(map, row, col)) return 0;

        if (map[row][col] != '.') {
            return 0;
        }

        map[row][col] = '#'; // Leaving out causes stack overflow

        return 1
            + countConnectedTilesRecursive(map, row-1, col)
            + countConnectedTilesRecursive(map, row+1, col)
            + countConnectedTilesRecursive(map, row, col-1)
            + countConnectedTilesRecursive(map, row, col+1);
    }

    /**
     * Counts connected walkable tiles iteratively using an explicit stack.
     *
     * @param map mutable map of tiles
     * @param startRow starting row
     * @param startCol starting column
     * @return number of connected walkable tiles
     */
    public static int countConnectedTilesIterative(char[][] map, int startRow, int startCol) {
        int count = 0;
        // Deques are preferred to Stacks on Java.
        Deque<CellPosition> stack = new ArrayDeque<>();
        stack.push(new CellPosition(startRow, startCol));

        while (!stack.isEmpty()) {
            CellPosition tile = stack.pop();
            // Avoiding unnecessary function calls later
            int row = tile.row();
            int col = tile.col();

            if (isOutOfBounds(map, row, col)) continue;

            if (map[row][col] == '.') {
                map[row][col] = '#'; // Leaving out causes stack overflow

                pushNeighbor(stack, row-1, col);
                pushNeighbor(stack, row+1, col);
                pushNeighbor(stack, row, col-1);
                pushNeighbor(stack, row, col+1);

                count++;
            }
        }

        return count;
    }

    /**
     * Returns true if the tournament bracket contains a match with the given target name.
     * This public method should call a recursive helper.
     *
     * @param root root of the bracket tree
     * @param target match name to search for
     * @return true if found, false otherwise
     */
    public static boolean containsMatch(BracketNode root, String target) {
        return containsMatchHelper(root, target);
    }

    /**
     * Helper method for recursive bracket tree search.
     *
     * @param node current node
     * @param target match name to search for
     * @return true if found, false otherwise
     */
    private static boolean containsMatchHelper(BracketNode node, String target) {
        if (node == null) return false;

        if (node.getMatchName().equals(target)) return true;

        return containsMatchHelper(node.getLeft(), target)
            || containsMatchHelper(node.getRight(), target);
    }

    /**
     * Optional utility students may use if they want to avoid repeating bounds checks.
     */
    public static boolean isOutOfBounds(char[][] map, int row, int col) {
        return row < 0 || row >= map.length || col < 0 || col >= map[row].length;
    }

    /**
     * Optional utility students may use in the iterative flood-fill.
     */
    public static void pushNeighbor(Deque<CellPosition> stack, int row, int col) {
        stack.push(new CellPosition(row, col));
    }
}
