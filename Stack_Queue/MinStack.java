package Stack_Queue;
/*
155. Min Stack
Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.
Implement the MinStack class:
MinStack() initializes the stack object.
void push(int value) pushes the element value onto the stack.
void pop() removes the element on the top of the stack.
int top() gets the top element of the stack.
int getMin() retrieves the minimum element in the stack.
You must implement a solution with O(1) time complexity for each function. 
*/
import java.util.Stack;

public class MinStack {
    long min;
    Stack<Long> stack;
    public MinStack() {
        stack=new Stack<>();
    }
    public void push(int value) {
      if(stack.isEmpty()){
            stack.push(0L);
            min=value;
        }
        else{
            stack.push(value-min);
            if(value<min) min=value;
        }
    }
    
    public void pop() {
        if(stack.isEmpty()) return;
        long pop= stack.pop();
        if(pop<0){
            min=min-pop;
        }
    }
    
    public int top() {
       long top=stack.peek();
        if(top>0){
            return (int) (top+min);
        } else{
            return (int) min;
        }
    }
    
    public int getMin() {
        if (stack.isEmpty()) return -1;
        return (int)min;
    }
}
