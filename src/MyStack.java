public class MyStack {
    
    // بالاترین ماشین
    public Node top;
    
    // ظرفیت کل این استک
    public int capacity;
    
    // تعداد ماشین‌هایی که الان پارک شدن
    public int size;
    
    // شماره این ردیف 
    public int id;

    // سازنده
    public MyStack(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.top = null;
        this.size = 0;
    }

    // Time Complexity: O(1)
    // 1. ورود ماشین به استک 
    // چون ممکنه جا نباشه  خروجی boolean گذاشتم تا بفهمیم موفق شدیم یا نه 
    public boolean push(Car c) {
        // اول چک میکنیم جا هست 
        if (this.size >= this.capacity) {
            System.out.println("!!! Stack shomare " + this.id + " pore! Nemitoonid mashin ezafe konid.");
            return false;
        }

        Node newNode = new Node(c);

        // ماشین جدید میاد جلوی top قبلی  وایمیسه
        newNode.next = this.top;
        
        // حالا ماشین جدید میشه top 
        this.top = newNode;
        
        // تعداد زیاد میشه
        this.size++;
        return true;
    }

    // Time Complexity: O(1)
    // 2 خروج ماشین از استک 
    public Car pop() {
        if (this.top == null) {
            System.out.println("Stack khaliye! Mashini nist.");
            return null;
        }

        // ماشینی که دم در هست رو برمیداریم
        Car temp = this.top.data;

        // نفر پشت سریش میاد دم در
        this.top = this.top.next;

        this.size--;
        return temp;
    }

    // Time Complexity: O(1)
    // 3. دیدن ماشین جلویی بدون برداشتن
    public Car peek() {
        if (this.top == null) {
            return null;
        }
        return this.top.data;
    }

    // Time Complexity: O(1)
    // چک کردن پر بودن 
    public boolean isFull() {
        return (this.size == this.capacity);
    }
    
    // Time Complexity: O(1)
    // چک کردن خالی بودن
    public boolean isEmpty() {
        return (this.size == 0);
    }




    // توابع پیشرفته

    // Time Complexity: O(m)
    // تابع  findPosition 
    // خروجی: عدد 1 یعنی نفر اول، عدد 2 یعنی نفر دوم و...
    // اگر پیدا نشد، -1 برمیگردونه
    public int findPosition(String searchId) {
        Node temp = this.top;
        int pos = 1; // شمارنده

        while (temp != null) {
            if (temp.data.id.equals(searchId)) {
                return pos; 
            }
            temp = temp.next;
            pos++;
        }

        return -1; // کل استک رو گشتیم و نبود
    }

    // --- شروع توابع مرتب سازی  ---

    //-- T(M)=2T(M/2)+M --
    // Time Complexity: O(m log m)
    public void sortStack() {
        // لیست رو مرتب میکنیم و سر جدید رو میذاریم توی top
        this.top = mergeSort(this.top);
        System.out.println("Stack shomare " + this.id + " moratab shod.");
    }

    // Time Complexity: O(m log m)
    // تابع اصلی بازگشتی
    private Node mergeSort(Node head) {
        // شرط توقف: اگر لیست خالی بود یا فقط یک عضو داشت
        if (head == null || head.next == null) {
            return head;
        }

        // 1. پیدا کردن وسط لیست
        Node middle = getMiddle(head);
        Node nextToMiddle = middle.next;

        // جدا کردن لیست به دو قسمت
        middle.next = null; // ارتباط وسط رو قطع میکنیم تا دو تا لیست جدا بشن

        // 2. مرتب کردن سمت چپ 
        Node left = mergeSort(head);

        // 3. مرتب کردن سمت راست 
        Node right = mergeSort(nextToMiddle);

        // 4. ادغام دو قسمت مرتب شده
        return sortedMerge(left, right);
    }

    // Time Complexity: O(m)
    // تابع کمکی: ادغام دو تا لیست که از قبل مرتب هستن
    private Node sortedMerge(Node a, Node b) {
        Node result = null;

        // اگر یکی خالی  بود، اون یکی رو برگردون
        if (a == null) return b;
        if (b == null) return a;

        // مقایسه پلاک ها 
        // اگر منفی باشه یعنی a کوچیکتره (یا الفبایی جلوتره)
        if (a.data.id.compareTo(b.data.id) <= 0) {
            result = a;
            result.next = sortedMerge(a.next, b);
        } else {
            result = b;
            result.next = sortedMerge(a, b.next);
        }
        return result;
    }

    // تابع کمکی: پیدا کردن وسط لیست پیوندی با استفاده از ایده لاکپشت و خرگوش 
    
    // Time Complexity: O(m)
    private Node getMiddle(Node head) {
        if (head == null) return head;

        Node slow = head;  //لاکپشت
        Node fast = head.next;   //خرگوش

        // هر دو حرکت خرگوش لاکپشت یک حرکت میکنه پس 
        // وقتی خرگوش برسه ته خط، لاکپشت رسیده وسط

        while (fast != null) {
            fast = fast.next;
            if (fast != null) {
                slow = slow.next;
                fast = fast.next;
            }
        }
        return slow;
    }
    
}