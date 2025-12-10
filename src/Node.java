public class Node {
    
    public Car data; // ماشینی که توی این گره هست
    public Node next; // اشاره گر به گره بعدی

    // سازنده گره
    public Node(Car c) {
        this.data = c;
        this.next = null; // اولش به جایی وصل نیست
    }
}