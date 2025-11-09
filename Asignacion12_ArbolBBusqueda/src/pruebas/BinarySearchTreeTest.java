package pruebas;

import implementaciones.BinarySearchTree;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class BinarySearchTreeTest {

    @Test
    public void testInsertAndToString() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(8);
        bst.insert(2);
        bst.insert(9);
        bst.insert(1);
        bst.insert(4);
        bst.insert(11);
        assertEquals("[1, 2, 4, 8, 9, 11]", bst.toStringInOrder());
    }

    @Test
    public void testRemove() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(8);
        bst.insert(2);
        bst.insert(9);
        bst.insert(1);
        bst.insert(4);
        bst.insert(11);
        bst.remove(4);
        bst.remove(9);
        bst.remove(8);
        assertEquals("[1, 2, 11]", bst.toStringInOrder());
    }

    @Test
    public void testHeightAndNodes() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(8);
        bst.insert(2);
        bst.insert(9);
        bst.insert(1);
        bst.insert(4);
        bst.insert(11);
        assertEquals(3, bst.getHeight());
        assertEquals(6, bst.getNumberNodes());
    }

    @Test
    public void testClearAndEmpty() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(8);
        bst.clear();
        assertTrue(bst.empty());
    }
}
