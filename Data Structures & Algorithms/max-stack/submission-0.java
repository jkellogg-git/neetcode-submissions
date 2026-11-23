class MaxStack {
    private Stack<int[]> stack;
    private Queue<int[]> maxHeap;
    private Set<Integer> removed;
    private int count;
    public MaxStack() {
        stack = new Stack<>();
        maxHeap = new PriorityQueue<>((a,b) -> b[0] != a[0] ? 
            Integer.compare(b[0], a[0]) : Integer.compare(b[1], a[1]));
        removed = new HashSet<>();
        count = 0;
    }
    
    public void push(int x) {
        stack.add(new int[] {x,count});
        maxHeap.add(new int[] {x,count});
        count++;
    }
    
    public int pop() {
        while (removed.contains(stack.peek()[1])){
            stack.pop();
        }
        int[] top = stack.pop();
        removed.add(top[1]);
        return top[0];
    }
    
    public int top() {
        while (removed.contains(stack.peek()[1])) {
            stack.pop();
        }
        return stack.peek()[0];
    }
    
    public int peekMax() {
        while (removed.contains(maxHeap.peek()[1])) {
            maxHeap.poll();
        }
        return maxHeap.peek()[0];
    }
    
    public int popMax() {
        while (removed.contains(maxHeap.peek()[1])) {
            maxHeap.poll();
        }
        int[] top = maxHeap.poll();
        removed.add(top[1]);
        return top[0];
    }
}

/**
 * Your MaxStack object will be instantiated and called as such:
 * MaxStack obj = new MaxStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.peekMax();
 * int param_5 = obj.popMax();
 */
