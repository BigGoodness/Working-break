import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    @Test
    public void testPush(){
        Stack stack = new Stack();

        stack.push(15);
        stack.push(30);

        assertEquals(2, stack.size());
    }

    @Test
    public void testPop(){
        Stack<Integer> stack = new Stack();

        stack.push(15);
        stack.push(30);

        int result = stack.pop();
        assertEquals(30, result);
    }

    @Test
    public void testPeek(){
        Stack<Integer> stack = new Stack();

        stack.push(15);
        stack.push(30);

        int result = stack.peek();
        assertEquals(30, result);
    }

    @Test
    public void testIsEmpty(){
        Stack stack = new Stack();
        assertTrue(stack.isEmpty());
    }


    @Test
    public void testSize(){
        Stack stack = new Stack();
        stack.push(15);
        stack.push(30);

        assertEquals(2, stack.size());
    }




}