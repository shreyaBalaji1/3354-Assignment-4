package chatgpt;

import org.example.Stack;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test Suite for Stack Data Structure Implementation
 * 
 * This class contains unit tests for verifying the functionality of the Stack
 * class.
 * I've organized the tests to cover:
 * 1. Basic stack operations (push, pop, peek)
 * 2. Stack state verification (isEmpty, isFull, size)
 * 3. Error conditions and edge cases
 * 4. Boundary testing
 * 
 * Each test includes detailed comments explaining what's being tested and why.
 * I've also included descriptive assertion messages to make test failures more
 * informative.
 * 
 * @author ChatGPT
 */
public class ChatGPTTest {

    /**
     * Test 1: Verifying Stack Initialization
     * 
     * Here's what we're testing:
     * 1. When a new stack is created, it should be empty
     * 2. A new stack should not be full (unless capacity is 0)
     * 3. Initial size should be 0
     * 
     * This test ensures proper initialization of the stack data structure.
     */
    @Test
    public void test1_verifyNewStackIsInitializedCorrectly() {
        Stack stack = new Stack(5);
        assertTrue("New stack should be empty", stack.isEmpty());
        assertFalse("New stack should not be full", stack.isFull());
        assertEquals("New stack should have size 0", 0, stack.size());
    }

    /**
     * Test 2: Push Operation and Size Tracking
     * 
     * Let's verify the following:
     * 1. Stack correctly updates its size after each push
     * 2. Elements can be added until capacity is reached
     * 3. Stack recognizes when it becomes full
     * 
     * We'll push three elements and check size after each operation.
     * This helps verify both the push operation and size tracking.
     */
    @Test
    public void test2_pushOperationAndSizeTracking() {
        Stack stack = new Stack(3);
        stack.push(1);
        assertEquals("Stack size should be 1 after one push", 1, stack.size());
        stack.push(2);
        assertEquals("Stack size should be 2 after two pushes", 2, stack.size());
        stack.push(3);
        assertEquals("Stack size should be 3 after three pushes", 3, stack.size());
        assertTrue("Stack should be full after pushing to capacity", stack.isFull());
    }

    /**
     * Test 3: LIFO (Last In, First Out) Behavior
     * 
     * A stack must follow LIFO ordering. Let's verify this by:
     * 1. Pushing three elements in sequence: 1, 2, 3
     * 2. Popping them off and verifying they come out as: 3, 2, 1
     * 3. Checking that the stack is empty after all pops
     * 
     * This test ensures the fundamental LIFO property of the stack.
     */
    @Test
    public void test3_verifyLIFOBehavior() {
        Stack stack = new Stack(3);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals("Last item pushed should be popped first", 3, stack.pop());
        assertEquals("Second-to-last item should be popped second", 2, stack.pop());
        assertEquals("First item pushed should be popped last", 1, stack.pop());
        assertTrue("Stack should be empty after popping all items", stack.isEmpty());
    }

    /**
     * Test 4: Peek Operation
     * 
     * The peek operation should:
     * 1. Return the top element without removing it
     * 2. Not affect the size of the stack
     * 3. Show the correct top element after stack changes
     * 
     * We'll verify these properties by:
     * - Peeking after one push
     * - Checking size remains unchanged
     * - Adding another element and peeking again
     */
    @Test
    public void test4_peekOperationBehavior() {
        Stack stack = new Stack(3);
        stack.push(10);
        assertEquals("Peek should return top element without removing it", 10, stack.peek());
        assertEquals("Size should remain unchanged after peek", 1, stack.size());
        stack.push(20);
        assertEquals("Peek should return new top element", 20, stack.peek());
        assertEquals("Size should still be 2 after peek", 2, stack.size());
    }

    /**
     * Test 5: Stack Overflow Protection
     * 
     * Let's ensure the stack prevents overflow by:
     * 1. Creating a stack with capacity 2
     * 2. Filling it to capacity
     * 3. Attempting to push one more element
     * 
     * Expected: IllegalStateException should be thrown when
     * attempting to push beyond capacity.
     */
    @Test(expected = IllegalStateException.class)
    public void test5_stackOverflowProtection() {
        Stack stack = new Stack(2);
        stack.push(1);
        stack.push(2);
        // This should throw IllegalStateException
        stack.push(3);
    }

    /**
     * Test 6: Stack Underflow Protection
     * 
     * Need to verify that the stack prevents underflow by:
     * 1. Creating a new empty stack
     * 2. Attempting to pop from it immediately
     * 
     * Expected: IllegalStateException should be thrown when
     * attempting to pop from an empty stack.
     */
    @Test(expected = IllegalStateException.class)
    public void test6_stackUnderflowProtection() {
        Stack stack = new Stack(2);
        // This should throw IllegalStateException
        stack.pop();
    }

    /**
     * Test 7: Empty Stack Peek Protection
     * 
     * Similar to underflow protection, we need to verify that:
     * 1. Creating a new empty stack
     * 2. Attempting to peek at it
     * 
     * Expected: IllegalStateException should be thrown when
     * attempting to peek at an empty stack.
     */
    @Test(expected = IllegalStateException.class)
    public void test7_emptyStackPeekProtection() {
        Stack stack = new Stack(2);
        // This should throw IllegalStateException
        stack.peek();
    }

    /**
     * Test 8: Invalid Capacity Handling
     * 
     * The stack constructor should validate its input:
     * 1. Attempt to create a stack with negative capacity
     * 
     * Expected: IllegalArgumentException should be thrown as
     * negative capacity makes no logical sense for a stack.
     */
    @Test(expected = IllegalArgumentException.class)
    public void test8_invalidCapacityValidation() {
        // This should throw IllegalArgumentException
        new Stack(-1);
    }

    /**
     * Test 9: Zero Capacity Stack Behavior
     * 
     * While unusual, a stack of capacity 0 should be valid and should:
     * 1. Be created successfully
     * 2. Report as empty (no elements can be stored)
     * 3. Report as full (no elements can be added)
     * 
     * This is an edge case that tests the logical consistency of the
     * implementation.
     */
    @Test
    public void test9_zeroCapacityStackBehavior() {
        Stack stack = new Stack(0);
        assertTrue("Zero-capacity stack should be empty", stack.isEmpty());
        assertTrue("Zero-capacity stack should be full", stack.isFull());
    }

    /**
     * Test 10: Stack Operation Reliability
     * 
     * Let's verify that the stack remains reliable over multiple operations:
     * 1. Perform multiple cycles of:
     * - Verify empty state
     * - Push elements
     * - Pop elements
     * - Verify empty state again
     * 
     * This test ensures the stack maintains consistency over repeated use.
     * It helps catch any potential memory leaks or state corruption issues.
     */
    @Test
    public void test10_stackReliabilityOverMultipleOperations() {
        Stack stack = new Stack(3);
        for (int cycle = 0; cycle < 3; cycle++) {
            assertTrue("Stack should be empty at start of cycle", stack.isEmpty());
            stack.push(1);
            stack.push(2);
            assertEquals("First pop should return last pushed item", 2, stack.pop());
            assertEquals("Second pop should return first pushed item", 1, stack.pop());
            assertTrue("Stack should be empty at end of cycle", stack.isEmpty());
        }
    }

    /**
     * Test 11: Extreme Value Handling
     * 
     * Important to verify the stack can handle the full range of integer values:
     * 1. Push Integer.MAX_VALUE
     * 2. Push Integer.MIN_VALUE
     * 3. Verify they can be retrieved correctly in LIFO order
     * 
     * This test ensures the stack properly handles extreme values
     * without any overflow or precision issues.
     */
    @Test
    public void test11_extremeValueHandling() {
        Stack stack = new Stack(3);
        stack.push(Integer.MAX_VALUE);
        stack.push(Integer.MIN_VALUE);
        assertEquals("Should retrieve MIN_VALUE first", Integer.MIN_VALUE, stack.pop());
        assertEquals("Should retrieve MAX_VALUE second", Integer.MAX_VALUE, stack.pop());
    }
}
