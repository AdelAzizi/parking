public class Main {
    public static void main(String[] args) {
        // ساخت پارکینگ با 3 تا استک، ظرفیت هر کدوم فقط 2 ماشین
        ParkingLot pl = new ParkingLot(3, 2);

        // --- چیدن سناریو ---
        System.out.println("--- 1. Amade sazi Parking ---");
        
        // استک 0 رو پر میکنیم (2 تا ماشین)
        // چون دستی push نداریم، از صف استفاده میکنیم و میفرستیم تو استک 0
        pl.arrival(new Car("A-Benz")); 
        pl.arrival(new Car("B-BMW"));
        pl.parkInSpecificStack(0);
        pl.parkInSpecificStack(0);

        // استک 1 رو نیمه پر میکنیم (1 ماشین)
        pl.arrival(new Car("C-Audi"));
        pl.parkInSpecificStack(1);

        // نمایش وضعیت قبل از جابجایی
        pl.printStatus();
        // وضعیت الان:
        // Stack 0: [Benz, BMW] (پر)
        // Stack 1: [Audi] (نصفه)
        // Stack 2: [] (خالی)

        // --- تست Relocate ---
        System.out.println("--- 2. Ejraye Relocate (az 0 be 1) ---");
        // دستور میدیم محتویات 0 بره توی 1.
        // منطق: BMW از 0 میاد بیرون. میره تو 1. (استک 1 پر میشه: Audi, BMW)
        // بعدش Benz از 0 میاد بیرون. میخواد بره تو 1 (پره!). پس میره تو 2.
        
        pl.relocate(0, 1);

        // --- بررسی نتیجه ---
        pl.printStatus();
    }
}