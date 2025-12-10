public class Main {
    public static void main(String[] args) {
        MyStack stack = new MyStack(1, 5); // ظرفیت 5

        // پلاک ها رو نامرتب وارد میکنیم (C, A, B)
        stack.push(new Car("C-Samand"));
        stack.push(new Car("A-Pride"));
        stack.push(new Car("B-Peugeot"));

        // 1. تست جستجو
        int pos = stack.findPosition("A-Pride");
        System.out.println("Jaygah A-Pride ghabl az sort: " + pos); 
        // A-Pride دومین ماشینی بود که وارد شد، ولی چون استک برعکسه:
        // C (ته) -> A (وسط) -> B (سر/top). پس A باید جایگاه 2 باشه.

        // 2. تست مرتب سازی
        System.out.println("Dar hale moratab sazi...");
        stack.sortStack();

        // الان ترتیب باید الفبایی شده باشه: A (سر/top) -> B -> C (ته)
        // نکته: توی MergeSort ما "لینک ها" رو جابجا کردیم.
        // لیست پیوندی ما الان شده: A -> B -> C
        // یعنی top الان باید A باشه.

        System.out.println("--- Bad az Sort ---");
        System.out.println("Top stack hast: " + stack.peek().id); // انتظار: A-Pride

        // بیایم همه رو خارج کنیم ببینیم ترتیب چجوریه
        while (!stack.isEmpty()) {
            System.out.println("Pop: " + stack.pop().id);
        }
        // ترتیب خروج باید A, B, C باشه (چون A الان top هست)
    }
}