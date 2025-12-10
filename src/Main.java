public class Main {
    public static void main(String[] args) {
        // پارکینگ با 3 تا استک، هر کدوم ظرفیت 2 ماشین
        ParkingLot pl = new ParkingLot(3, 2);

        System.out.println("=== 1. Voroode Mashin ha be Saf ===");
        pl.arrival(new Car("Benz"));
        pl.arrival(new Car("BMW"));
        pl.arrival(new Car("Audi"));
        pl.arrival(new Car("Ford"));

        System.out.println("\n=== 2. Park kardan ===");
        // اولی میره تو اولین جای خالی (Stack 0)
        pl.parkInFirstAvailable(); 
        
        pl.printStatus();
        
        // دومی رو دستی میفرستیم تو Stack 1
        pl.parkInSpecificStack(1);
        
        pl.printStatus();
        // سومی میره تو اولین جای خالی (Stack 0 - چون ظرفیتش 2 بود و الان 1 دونه داره)
        pl.parkInFirstAvailable();
        
        pl.printStatus();
        // چهارمی میره تو اولین جای خالی (Stack 0 پر شده، باید بره Stack 1)
        pl.parkInFirstAvailable();

        pl.printStatus();

        System.out.println("=== 3. Jostojoo (Find) ===");
        // Benz اولین ماشینی بود که رفت تو Stack 0. بعدش Audi رفت روش.
        // پس Benz باید عمق 2 باشه توی Stack 0.
        pl.findCar("Benz");
        pl.findCar("nenz");
        

        System.out.println("\n=== 4. Khorooj (Exit) ===");
        // تلاش برای خروج Benz (چون Audi روش هست، نباید بتونه خارج بشه)
        pl.exitCar("Benz");

        // تلاش برای خروج Audi (چون روی Stack 0 هست، باید خارج بشه)
        pl.exitCar("Audi");
        
        // حالا که Audi رفت، Benz آزاد میشه. دوباره امتحان میکنیم
        pl.exitCar("Benz");
    }
}