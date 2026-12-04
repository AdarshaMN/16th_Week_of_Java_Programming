//circular queue using array
//Approach:
//1) one array location is always empty -- sacrifice
//bcoz to avoid empty or full.
//Approach:
//2) front points to the empty location
//3) rear point to last inserted element.
//Empty Condition: front == Rear
//Full Condition: (rear + 1) % size == Front
//Bcoz one location is always empty.an array of size of n is store only N-1 elements
//Time Complexity: Enqueue -- O(1), Dequeue -- O(1)
//Space Complexity: O(n)

public class CircularQueue {

    int size;
    int front;
    int rear;
    int queue[];

    //constructor: creates a circular queue.
    //initially: front = 0, rear = 0
    //queue is empty bcoz front == rear

    CircularQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

    //check if queue is full
    //Queue becomes full when next position of rear becomes front

    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    //check if empty
    public boolean isEmpty()
    {
        return front == rear;
    }

    //insert element --enqueue
    //step 1:
    //check if the queue is full
    //Move rear one step
    //insert element
    public void enQueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is Full");
            return;
        }

        rear = (rear + 1) % size;
        queue[rear] = value;
    }

    //Delete Element --Dequeue.
    //step 1:
    //check if the queue is empty
    //Move front one step
    //return removed element
    public int deQueue()
    {
        if(isEmpty())
        {
            System.out.println("Dequeue is Empty");
            return -1;
        }

        front = (front + 1) % size;
        return queue[front];
    }

    //return front Element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("queue is Empty");
            return -1;
        }
        return queue[(front + 1) % size];
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }
        int result = (front + 1) % size;
        do
        {
            System.out.println(queue[result] + " ");
            result = (result + 1) % size;

        }while(result != (rear + 1) % size);

        System.out.println();
    }
}
