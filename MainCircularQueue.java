public class MainCircularQueue {
    
    public static void main(String[] args) {
        
        CircularQueue cq = new CircularQueue(6);
        
        cq.enQueue(10);
        cq.enQueue(20);
        cq.enQueue(30);
        cq.enQueue(40);
        cq.enQueue(50);
        cq.enQueue(60);

        cq.display();
        System.out.println();

        System.out.println("Delete: " + cq.deQueue());
        System.out.println("Delete: " + cq.deQueue());

        System.out.println();

        cq.display();

        System.out.println();

        cq.enQueue(70);
        cq.enQueue(80);

        cq.display();
    }
}
