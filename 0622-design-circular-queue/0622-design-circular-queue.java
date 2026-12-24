class MyCircularQueue {
    int front;
    int rear;
    int cap;
    int size;
    int[] queue;

    public MyCircularQueue(int k) {
        this.queue=new int[k];
        this.size=0;
        this.cap=k;
        this.front=0;
        this.rear=0;
    }
    
    public boolean enQueue(int value) {
        if(cap==size){
            return false;
        }
        rear = (rear)%cap;
        queue[rear++]=value;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        if(size==0){
            return false;
        }
        front = (front+1)%cap;
        size--;
        return true;
    }
    
    public int Front() {
        if(size==0){
            return -1;
        }
        return queue[front];
    }
    
    public int Rear() {
        if(size==0){
            return -1;
        }
        return queue[rear-1];
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size==cap;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */