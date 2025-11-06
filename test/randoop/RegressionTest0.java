package randoop;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.example.Stack;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

    @Test
    public void test001() throws Throwable {
        Stack stack0 = new Stack(5);
        assertTrue(stack0.isEmpty());
        assertFalse(stack0.isFull());
        assertEquals(0, stack0.size());
    }

    @Test
    public void test002() throws Throwable {
        Stack stack0 = new Stack(3);
        stack0.push(1);
        assertEquals(1, stack0.size());
        assertEquals(1, stack0.peek());
        assertFalse(stack0.isFull());
    }

    @Test
    public void test003() throws Throwable {
        Stack stack0 = new Stack(3);
        stack0.push(1);
        stack0.push(2);
        stack0.push(3);
        assertTrue(stack0.isFull());
        assertEquals(3, stack0.size());
    }

    @Test
    public void test004() throws Throwable {
        Stack stack0 = new Stack(2);
        stack0.push(1);
        stack0.push(2);
        assertEquals(2, stack0.pop());
        assertEquals(1, stack0.pop());
        assertTrue(stack0.isEmpty());
    }

    @Test
    public void test005() throws Throwable {
        Stack stack0 = new Stack(2);
        stack0.push(42);
        stack0.push(43);
        assertEquals(43, stack0.peek());
        assertEquals(2, stack0.size());
    }

    @Test(expected = IllegalStateException.class)
    public void test006() throws Throwable {
        Stack stack0 = new Stack(1);
        stack0.push(1);
        stack0.push(2); // should throw IllegalStateException
    }

    @Test(expected = IllegalStateException.class)
    public void test007() throws Throwable {
        Stack stack0 = new Stack(1);
        stack0.pop(); // should throw IllegalStateException
    }

    @Test(expected = IllegalStateException.class)
    public void test008() throws Throwable {
        Stack stack0 = new Stack(1);
        stack0.peek(); // should throw IllegalStateException
    }

    @Test
    public void test009() throws Throwable {
        Stack stack0 = new Stack(4);
        for (int i = 0; i < 4; i++) {
            stack0.push(i);
        }
        for (int i = 3; i >= 0; i--) {
            assertEquals(i, stack0.pop());
        }
    }

    @Test(expected = IllegalStateException.class)
    public void test010() throws Throwable {
        Stack stack0 = new Stack(0);
        stack0.push(1); // should throw IllegalStateException
    }

    // Helper method to maintain Junit 3 compatibility
    public static void assertTrue(boolean condition) {
        org.junit.Assert.assertTrue(condition);
    }

    // Helper method to maintain Junit 3 compatibility
    public static void assertFalse(boolean condition) {
        org.junit.Assert.assertFalse(condition);
    }

    // Helper method to maintain Junit 3 compatibility
    public static void assertEquals(int expected, int actual) {
        org.junit.Assert.assertEquals(expected, actual);
    }
}
