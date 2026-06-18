public class Main {
    public static void main (String[] args) {
        Circle circle = new Circle();
        System.out.println("Hình tròn mặc định là : "+circle);
        circle = new Circle(2,"blue");
        System.out.println("Hình tròn tùy chỉnh là : "+circle);
        System.out.println("Diện tích hình tròn là : "+circle.getArea());
        Cylinder cylinder = new Cylinder();
        System.out.println("Kiểm thử lớp Cylinder");
        cylinder = new Cylinder(5);
        System.out.println("Hinh trụ mặc định "+cylinder);
        Cylinder cylinder1 = new Cylinder(6,"yellow",2);
        System.out.println("Bán kính hình trụ là :"+cylinder.getRadius());
        System.out.println("Diện tích đáy của hình trụ là : "+cylinder.getArea());
        System.out.println("Thể tích hình trụ là : "+cylinder.getVolume());
    }
}