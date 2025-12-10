public class MyStack {
    
    // بالاترین ماشین
    public Node top;
    
    // ظرفیت کل این کوچه (m)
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

    // 1. ورود ماشین به استک (Push)
    // چون ممکنه جا نباشه  خروجی boolean گذاشتم تا بفهمیم موفق شدیم یا نه 
    public boolean push(Car c) {
        // اول چک میکنیم جا هست 
        if (this.size >= this.capacity) {
            System.out.println("!!! Stack shomare " + this.id + " pore! Nemitoonid mashin ezafe konid.");
            return false;
        }

        Node newNode = new Node(c);

        // ماشین جدید میاد جلوی ماشین قبلی (top قبلی) وایمیسه
        newNode.next = this.top;
        
        // حالا ماشین جدید میشه top 
        this.top = newNode;
        
        // تعداد زیاد میشه
        this.size++;
        return true;
    }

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

    // 3. دیدن ماشین جلویی بدون برداشتن (Peek)
    public Car peek() {
        if (this.top == null) {
            return null;
        }
        return this.top.data;
    }

    // چک کردن پر بودن (کارمون رو توی پارکینگ راحت میکنه)
    public boolean isFull() {
        return (this.size == this.capacity);
    }
    
    // چک کردن خالی بودن
    public boolean isEmpty() {
        return (this.size == 0);
    }




    // ---------------------------------------------------------
    // توابع پیشرفته
    // ---------------------------------------------------------

    // پیدا کردن جایگاه یک ماشین بر اساس پلاک
    // خروجی: عدد 1 یعنی نفر اول (top)، عدد 2 یعنی نفر دوم و...
    // اگر پیدا نشد، -1 برمیگردونه
    
    public int findPosition(String searchId) {
        Node temp = this.top; // از سر کوچه شروع میکنیم
        int pos = 1;          // شمارنده

        while (temp != null) {
            if (temp.data.id.equals(searchId)) {
                return pos; // پیدا شد!
            }
            // میریم بعدی
            temp = temp.next;
            pos++;
        }

        return -1; // کل استک رو گشتیم و نبود
    }

    // --- شروع توابع مرتب سازی (Merge Sort) ---

    public void sortStack() {
        // لیست رو مرتب میکنیم و سر جدید رو میذاریم توی top
        this.top = mergeSort(this.top);
        System.out.println("Stack shomare " + this.id + " moratab shod.");
    }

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
    
    private Node getMiddle(Node head) {
        if (head == null) return head;

        Node slow = head;  //لاکپشت
        Node fast = head.next;   //خرگوش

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