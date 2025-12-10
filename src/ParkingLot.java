public class ParkingLot {
    
    // صف ورودی 
    public MyQueue queue;
    
    // آرایه ای از استک ها 
    public MyStack[] stacks; 

    // سازنده پارکینگ
    // n: تعداد استک ها
    // m: ظرفیت هر استک
    public ParkingLot(int n, int m) {
        this.queue = new MyQueue();
        
        // ساختن آرایه
        this.stacks = new MyStack[n];

        // ساخت استک ها
        for (int i = 0; i < n; i++) {
            // شماره استک ها رو از 0 میذاریم تا n-1
            this.stacks[i] = new MyStack(i, m);
        }
    }

    // Time Complexity: O(1)
    // 1. ورود ماشین به صف انتظار 
    public void arrival(Car c) {
        queue.enqueue(c);
        System.out.println("Mashin " + c.id + " vared saf shod.");
    }

    // Time Complexity: O(n)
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

    // Time Complexity: O(1)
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

    // Time Complexity: O(n * m)
    //باید در تمام استک ها که n تا است جست و جو کنیم که هر استک m تا ماشین دارد 
    // 4. پیدا کردن ماشین 
    public void findCar(String carId) {
        boolean found = false;
        
        // حلقه روی تمام استک‌ها 
        for (int i = 0; i < stacks.length; i++) {
            
            // این تابع توی MyStack میره و میشماره ببینه ماشین چندمین گره هست
            // اگر پیدا نکنه -1 میده
            int nodePosition = stacks[i].findPosition(carId);
            
            if (nodePosition != -1) {

                System.out.println("\n= Natije Jostojoo =");
                System.out.println("Mashin: " + carId + "Shomare Stack: " + i +"Shomare Node (Jaygah): " + nodePosition);
                System.out.println("=======================\n");
                
                found = true;
                break; 
            }
        }

        if (!found) {
            System.out.println("!!! Mashin " + carId + " dar hichkoodam az Stack ha nist. !!!");
        }
    }

    // Time Complexity: O(n)
    // 5. خروج ماشین 
    public void exitCar(String carId) {
        boolean exited = false;

        for (int i = 0; i < stacks.length; i++) {
            // اول چک میکنیم استک خالی نباشه
            if (!stacks[i].isEmpty()) {
                // چک میکنیم ماشینِ سرِ استک، همونیه که میخوایم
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


    // Time Complexity: O(m * n)
    //در بدترین حالت باید m ماشین در اسک iرو به n-j+1 استک بعدی ببره 
    // 6. جابجایی بین دو استک 
    public void relocate(int i, int j) {
        
        // اول چک کنیم شماره ها درست باشه 
        if (i < 0 || i >= stacks.length || j < 0 || j >= stacks.length) {
            System.out.println("Khata: Shomare Stack ha namotabar ast.");
            return;
        }

        if (i == j) {
            System.out.println("Khata: Mabda va Maghsad nemitavanad yeki bashad.");
            return;
        }

        System.out.println("\n>>> Shoroo jabejay az Stack " + i + " be samt Stack " + j + " >>>");

        // تا وقتی استک مبدا (i) خالی نشدهادمه بده 
        while (!stacks[i].isEmpty()) {
            
            // 1. برداشتن ماشین از مبدا
            Car movingCar = stacks[i].pop();

            // 2. پیدا کردن جای خالی (از j شروع میکنیم میریم جلو)
            int currentDest = j;
            boolean isParked = false;

            // حلقه میزنیم تا یه استک خالی پیدا کنیم (j, j+1, j+2 ...)
            while (currentDest < stacks.length) {
                
                // اگر این استک جا داشت، پارک میکنیم 
                if (!stacks[currentDest].isFull()) {
                    stacks[currentDest].push(movingCar);
                    System.out.println("Mashin " + movingCar.id + " montaghel shod be Stack " + currentDest);
                    isParked = true;
                    break; // چون پارک شد خارج میشیم تا ماشین بعدی رو پارک کنیم 
                }
                
                // اگر پر بود، میریم سراغ استک بعدی
                currentDest++;
            }

            // اگر به ته پارکینگ رسیدیم و هنوز جا پیدا نکردیم!
            if (!isParked) {
                System.out.println("!!! Hoshdar: Jaye khali baraye " + movingCar.id + " peyda nashod  !!!");
                // اینجا ماشین  بیرون میمونه چون طبق پروژه Stack i حتما باید خالی بشه
            }
        }
        
        System.out.println(">>> Payan jabejay (Stack " + i + " kamelan khali shod) <<<\n");
    }
    
    // Time Complexity: O(n)
    // نمایش وضعیت کلی  (برای دیباگ کردن ساده تر و نمایش بهتر )
    public void printStatus() {
        System.out.println("\n--- Vaziat Parking ---");
        for (int i=0; i<stacks.length; i++) {
            System.out.println("Stack " + i + ": " + stacks[i].size + "/" + stacks[i].capacity + " mashin.");
        }
        System.out.println("----------------------\n");
    }
}