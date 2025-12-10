public class Main {
    public static void main(String[] args) {
        // ساختن یک استک با شماره 1 و ظرفیت فقط 2 ماشین
        MyStack stack = new MyStack(1, 2);

        Car c1 = new Car("Pride");
        Car c2 = new Car("Peugeot");
        Car c3 = new Car("Samand");

        System.out.println("--- Shoroo Park ---");
        
        // 1. پارک کردن پراید
        stack.push(c1);
        System.out.println("Pride park shod.");

        // 2. پارک کردن پژو
        stack.push(c2);
        System.out.println("Peugeot park shod.");

        // 3. تلاش برای پارک سمند (باید ارور بده)
        boolean result = stack.push(c3);
        if (!result) {
            System.out.println("Natoonestin Samand ro park konim.");
        }

        System.out.println("\n--- Shoroo Khorooj ---");

        // 4. خروج اول (باید پژو باشه، چون آخرین نفر اومده بود)
        Car out1 = stack.pop();
        System.out.println("Khorooj aval: " + out1.id); // انتظار: Peugeot

        // 5. خروج دوم (باید پراید باشه)
        Car out2 = stack.pop();
        System.out.println("Khorooj dovom: " + out2.id); // انتظار: Pride
    }
}