public class ParkingLot {
    
    // صف ورودی (دمِ در)
    public MyQueue queue;
    
    // آرایه ای از استک ها (ردیف های پارک)
    public MyStack[] stacks; 

    // سازنده پارکینگ
    // n: تعداد ردیف ها (تعداد استک ها)
    // m: ظرفیت هر ردیف
    public ParkingLot(int n, int m) {
        this.queue = new MyQueue();
        
        // ساختن آرایه
        this.stacks = new MyStack[n];
        
        // حالا باید دونه دونه استک ها رو بسازیم
        for (int i = 0; i < n; i++) {
            // شماره استک ها رو از 0 میذاریم تا n-1
            this.stacks[i] = new MyStack(i, m);
        }
    }

    // 1. ورود ماشین به صف انتظار 
    public void arrival(Car c) {
        queue.enqueue(c);
        System.out.println("Mashin " + c.id + " vared saf shod.");
    }

    // 2. پارک کردن در اولین جای خالی
    public void parkInFirstAvailable() {
        if (queue.isEmpty()) {
            System.out.println("Safi voojood nadarad! ");
            return;
        }

        // اول چک میکنیم ببینیم کدوم استک جا داره
        int foundStackIndex = -1;
        for (int i = 0; i < stacks.length; i++) {
            if (!stacks[i].isFull()) {
                foundStackIndex = i;
                break; 
            }
        }

        if (foundStackIndex != -1) {
            // جا هست
            Car c = queue.dequeue();
            // ماشین رو از اول صف بر میداریم و میزاریم اخر استکی که پیدا کردیم 
            stacks[foundStackIndex].push(c);
            System.out.println("Mashin " + c.id + " raft dar Stack shomare " + foundStackIndex);
        } else {
            // هیچ جا خالی نبود
            System.out.println("!!! Hoshdar: Hameye parking ha por hastand !!!");
        }
    }

    // 3. پارک کردن در یک استک مشخص 
    public void parkInSpecificStack(int stackId) {
        if (queue.isEmpty()) {
            System.out.println("Safi nist.");
            return;
        }

        // چک کنیم شماره استک معتبر باشه
        if (stackId < 0 || stackId >= stacks.length) {
            System.out.println("Shomare Stack eshtebah ast.");
            return;
        }

        // چک کنیم جا داره یا نه
        if (stacks[stackId].isFull()) {
            System.out.println("Stack shomare " + stackId + " por ast.");
            return;
        }

        // انتقال از صف به استک
        Car c = queue.dequeue();
        stacks[stackId].push(c);
        System.out.println("Mashin " + c.id + " raft be Stack " + stackId);
    }

    // 4. پیدا کردن ماشین 
    // 4. پیدا کردن ماشین (Find) با گزارش دقیق طبق PDF
    public void findCar(String carId) {
        boolean found = false;
        
        // حلقه روی تمام استک‌ها (کوچه‌ها)
        for (int i = 0; i < stacks.length; i++) {
            
            // این تابع توی MyStack میره و میشماره ببینه ماشین چندمین گره هست
            // اگر پیدا نکنه -1 میده
            int nodePosition = stacks[i].findPosition(carId);
            
            if (nodePosition != -1) {
                System.out.println("\n=== Natije Jostojoo ===");
                System.out.println("Mashin: " + carId);
                System.out.println("Shomare Stack: " + i); // این شماره استک هست
                System.out.println("Shomare Node (Jaygah): " + nodePosition); // اینم جایگاهش در لیست پیوندی
                System.out.println("=======================\n");
                
                found = true;
                break; // پیدا شد، دیگه بقیه رو نگرد
            }
        }

        if (!found) {
            System.out.println("!!! Mashin " + carId + " dar hichkoodam az Stack ha nist. !!!");
        }
    }

    // 5. خروج ماشین (Exit)
    // طبق پروژه: فقط اگر ماشین دمِ درِ (Top) یکی از استک ها باشه میتونه خارج بشه
    public void exitCar(String carId) {
        boolean exited = false;

        for (int i = 0; i < stacks.length; i++) {
            // اول چک میکنیم استک خالی نباشه که ارور نده
            if (!stacks[i].isEmpty()) {
                // چک میکنیم ماشینِ سرِ استک، همونیه که میخوایم؟
                if (stacks[i].peek().id.equals(carId)) {
                    stacks[i].pop(); // حذفش میکنیم
                    System.out.println("Mashin " + carId + " az Stack " + i + " kharej shod .");
                    exited = true;
                    break;
                }
            }
        }

        if (!exited) {
            System.out.println("Khata: Mashin " + carId + " ya nist, ya zire mashin haye dige gir karde!");
        }
    }
    
    // نمایش وضعیت کلی (برای دیباگ خودمون)
    public void printStatus() {
        System.out.println("\n--- Vaziat Parking ---");
        for (int i=0; i<stacks.length; i++) {
            System.out.println("Stack " + i + ": " + stacks[i].size + "/" + stacks[i].capacity + " mashin.");
        }
        System.out.println("----------------------\n");
    }
}