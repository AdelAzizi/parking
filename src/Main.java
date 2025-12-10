public class Main {
    public static void main(String[] args) {
        // ساختن صف
        MyQueue queue = new MyQueue();

        // دو تا ماشین میسازیم
        Car c1 = new Car("Pride-111");
        Car c2 = new Car("Peugeot-206");

        // ماشین ها وارد صف میشن
        System.out.println("Vared shodan be saf...");
        queue.enqueue(c1);
        queue.enqueue(c2);

        // حالا یکی رو از صف خارج میکنیم
        Car output1 = queue.dequeue();
        System.out.println("In mashin az saf raft biroon: " + output1.id);
        Car output2= queue.dequeue();
        System.out.println("In mashin az saf raft biroon: " + output2.id);
        


        // چک کنیم نفر بعدی کیه (بدون اینکه حذفش کنیم دستی نگاه میکنیم)
        if (queue.front != null) {
            System.out.println("Nafar badi ke nobateshe: " + queue.front.data.id);
        }
    }
}