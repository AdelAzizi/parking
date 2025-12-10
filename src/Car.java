public class Car {
    
    // شماره پلاک ماشین
    public String id; 

    // تابع سازنده: وقتی ماشین جدید میسازیم این اجرا میشه
    public Car(String id) {
        this.id = id;
    }

    // این تابع باعث میشه وقتی ماشین رو چاپ میکنیم، آدرس حافظه نده، پلاکش رو بنویسه
    public String toString() {
        return  this.id;
    }
}