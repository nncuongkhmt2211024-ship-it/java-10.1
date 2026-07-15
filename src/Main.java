// Class Main để chạy chương trình
public class Main {
    public static void main(String[] args) {
        // Tạo đối tượng Dog với tên "Buddy"
        Dog d = new Dog("Buddy");

        // Gọi phương thức makeSound()
        d.makeSound();

        // In tên của Dog để kiểm tra constructor hoạt động đúng
        System.out.println("Dog's name is: " + d.name);
    }
}