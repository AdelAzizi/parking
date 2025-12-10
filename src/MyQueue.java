public class MyQueue {
    
    // اشاره به اول صف (برای خروج)
    public Node front;
    // اشاره به آخر صف (برای ورود)
    public Node rear;

    // سازنده: اولش صف خالیه
    public MyQueue() {
        this.front = null;
        this.rear = null;
    }

    // Time Complexity: O(1)
    // 1. اضافه کردن به صف (enqueue)
    // ماشین میاد ته صف وایمیسه
    public void enqueue(Car c) {
        Node newNode = new Node(c);

        // اگر صف کلا خالی بود
        if (this.rear == null) {
            this.front = newNode;
            this.rear = newNode;
        }
        // اگر صف خالی نبود 
         else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
    }

    // Time Complexity: O(1)
    // 2. برداشتن از صف 
    // ماشین از سر صف خارج میشه تا بره پارک کنه
    public Car dequeue() {
        // اگر صف خالیه، null برنمیگردونیم
        if (this.front == null) {
            return null;
        }

        // اگر خالی نبود 
        Car temp = this.front.data;

        // حالا نفر دوم میشه نفر اول
        this.front = this.front.next;

        // اگر صف کلا خالی شد (یعنی فقط یک نفر بود و رفت)
        if (this.front == null) {
            this.rear = null;
        }

        return temp; // ماشین رو تحویل میدیم
    }

    // Time Complexity: O(1)
    // 3. چک کردن اینکه صف خالیه یا نه
    public boolean isEmpty() {
        return (this.front == null);
    }
}