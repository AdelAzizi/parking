public class Main {
    public static void main(String[] args) {
        // ساختن دو تا ماشین تستی
        Car c1 = new Car("11-A-111");
        Car c2 = new Car("22-B-222");

        // وصل کردن دستی این ها به هم (مثل زنجیر)
        Node n1 = new Node(c1);
        Node n2 = new Node(c2);

        n1.next = n2; // نود اول اشاره میکنه به نود دوم

        // چاپ خروجی برای اطمینان
        System.out.println("Node aval: " + n1.data);
        // اینجا میرم سراغ next تا ببینم چی توش هست
        System.out.println("Node badi: " + n1.next.data); 
    }
}