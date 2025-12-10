public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   PROJE SAKHTEMAN DADE (ParkingLot)     ");
        System.out.println("=================================================\n");

        // بخش ۱: ساختار پارکینگ 

        // پارکینگ با ۳ تا استک (n=3) و ظرفیت هر کدام ۳ ماشین (m=3)
        System.out.println(">>> 1. Ijad Parking (n=3, m=3) <<<");
        ParkingLot pl = new ParkingLot(3, 3);
        pl.printStatus();


        // بخش ۲: صف ورودی و ورود به پارکینگ 

        System.out.println("\n>>> 2. Voroode Mashin ha be Saf (Queue) <<<");
        pl.arrival(new Car("A-Benz"));
        pl.arrival(new Car("B-BMW"));
        pl.arrival(new Car("C-Audi"));
        pl.arrival(new Car("D-Ford"));
        pl.arrival(new Car("E-Tesla"));


        // بخش ۳: انتقال از صف به استک‌ها 

        System.out.println("\n>>> 3. Park kardan <<<");
        
        // الف) ورود به اولین جای خالی
        System.out.println("--- Park in First Available (Benz, BMW, Audi bayad beran Stack 0) ---");
        pl.parkInFirstAvailable(); // Benz -> Stack 0
        pl.parkInFirstAvailable(); // BMW -> Stack 0
        pl.parkInFirstAvailable(); // Audi -> Stack 0 

        // ب) تلاش برای ورود به استک پر 
        System.out.println("--- Test Stack Por ---");
        pl.parkInSpecificStack(0); // باید خطا بده چون Stack 0 پره

        // ج) ورود به استک مشخص (Ford رو میفرستیم Stack 2)
        System.out.println("--- Park in Specific Stack  ---");
        pl.parkInSpecificStack(2); 

        // د) ورود باقی مانده به اولین جای خالی (Tesla باید بره Stack 1 چون 0 پره)
        pl.parkInFirstAvailable(); 

        pl.printStatus();


        // بخش ۴: تابع Find 

        System.out.println("\n>>> 4. Test Tabe Find (Jostojoo) <<<");
        
        pl.findCar("A-Benz");

        // جستجوی ماشینی که وجود ندارد
        pl.findCar("X-perayd");


        // بخش ۵: خروج خودرو 

        System.out.println("\n>>> 5. Test Tabe Khorooj  <<<");

        // الف) تلاش برای خروج ماشینی که وسط گیر کرده (BMW زیر Audi هست)
        System.out.print("Talash baraye khorooj B-BMW: ");
        pl.exitCar("B-BMW"); // باید خطا بده

        // ب) خروج ماشینی که رو هست (Audi)
        System.out.print("Talash baraye khorooj C-Audi: ");
        pl.exitCar("C-Audi"); // باید موفق بشه

        // ج) حالا که Audi رفت، BMW آزاد میشه
        System.out.print("Talash mojadad baraye khorooj B-BMW: ");
        pl.exitCar("B-BMW"); // باید موفق بشه

        pl.printStatus();


        // بخش ۶: مرتب‌سازی (Merge Sort)

        System.out.println("\n>>> 6. Test Algorithm Merge Sort <<<");
        
        // اول Stack 1 رو با حروف نامرتب پر میکنیم
        // الان توش Tesla هست. دو تا دیگه دستی اضافه میکنیم برای تست
        MyStack s1 = pl.stacks[1];
        s1.push(new Car("Z-Zamyad"));
        s1.push(new Car("K-Khavar"));
        
        System.out.println("Ghabl az Sort (Stack 1):");
        Node temp = s1.top;
        while(temp != null) { System.out.print(temp.data.id + " -> "); temp = temp.next; }
        System.out.println("null");

        // انجام مرتب سازی
        s1.sortStack();

        System.out.println("Bad az Sort (Bayad alfabayi bashe:");
        
        temp = s1.top;
        while(temp != null) { System.out.print(temp.data.id + " -> "); temp = temp.next; }
        System.out.println("null");


        // بخش ۷: جابجایی بین استک‌ها 

        System.out.println("\n>>> 7. Test Tabe Relocate (Jabejayi) <<<");
        
        // سناریو: میخوایم محتویات Stack 1 رو بریزیم توی Stack 2.
        // Stack 1 الان ۳ تا ماشین داره.
        // Stack 2 الان ۱ ماشین داره (Ford) و ظرفیتش ۳ هست.
        // پس ۲ تا ماشین میرن تو Stack 2، و آخری باید سرریز بشه بیرون.
        // چون توی پروژه گفته شده که توی صف های بعدی قرار بگیره صف بعدی هم وجود نداره پس از پارکینگ خارج میشه کلا .


        // وضعیت فعلی رو ببینیم
        pl.printStatus();

        System.out.println("Dastoor: Relocate az Stack 1 be Stack 2...");
        pl.relocate(1, 2);

        System.out.println("--- Natije Relocate ---");
        pl.printStatus();
        
        
       
    }
}