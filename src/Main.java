/*
class Student {
    String name;
    String course;
    int age;

    Student(String name, String course, int age) {
        this.name = name;
        this.course = course;
        this.age = age;
    }

    void info() {
        System.out.println("Name: " + name + ", Course: " + course + ", Age: " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Jamshid", "Economics", 21);
        s1.info();
    }
}
*/
/*
class Shape {
    String name;
    String color;
    double perimeter;
    double square;

    Shape(String name, String color, double perimeter, double square) {
        this.name = name;
        this.color = color;
        this.perimeter = perimeter;
        this.square = square;
    }

    void show() {
        System.out.println("Name: " + name + ", Color: " + color + ", Perimeter: " + perimeter + ", Square: " + square);
    }

    void showPerimeter() {
        System.out.println("Perimeter: " + perimeter);
    }

    public static void main(String[] args) {
        Shape sh = new Shape("Circle", "Red", 31.4, 78.5);
        sh.show();
        sh.showPerimeter();
    }
}
*/



/*
class Contact {
    String name;
    String number;

    Contact(String name, String number) {
        this.name = name;
        this.number = number;
    }

    void show() {
        System.out.println("Name: " + name + ", Number: " + number);
    }

    public static void main(String[] args) {
        Contact c1 = new Contact("Jamshid", "+998914515592");
        c1.show();
    }
}
*/




/*
class Laptop {
    double screenSize;
    int batteryCellCount;
    String modelName;
    String serialNumber;
    String color;

    Laptop(double screenSize, int batteryCellCount, String modelName, String serialNumber, String color) {
        this.screenSize = screenSize;
        this.batteryCellCount = batteryCellCount;
        this.modelName = modelName;
        this.serialNumber = serialNumber;
        this.color = color;
    }

    void chopEtish() {
        System.out.println("Screen: " + screenSize + ", Battery: " + batteryCellCount +
                ", Model: " + modelName + ", Serial: " + serialNumber + ", Color: " + color);
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop(15.6, 4, "HP Victus", "SN12345", "DarkBlue");
        l1.chopEtish();
    }
}
*/

/*
class Rectangle {
    int width;
    int height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    void display() {
        System.out.println(width + " " + height);
    }

    int square() {
        return width * height;
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 10);
        r1.display();
        System.out.println("Area: " + r1.square());
    }
}
*/

/*
class Avtomobil {
    String marka;
    String model;
    int yil;

    Avtomobil(String marka, String model, int yil) {
        this.marka = marka;
        this.model = model;
        this.yil = yil;
    }

    void info() {
        System.out.println("Marka: " + marka + ", Model: " + model + ", Yil: " + yil);
    }

    public static void main(String[] args) {
        Avtomobil car = new Avtomobil("Chevrolet", "Cobalt", 2024);
        car.info();
    }
}
*/

/*
class HisobKitob {
    int a;
    int b;

    HisobKitob(int a, int b) {
        this.a = a;
        this.b = b;
    }

    int qoshish() {
        return a + b;
    }

    int ayirish() {
        return a - b;
    }

    int kopaytirish() {
        return a * b;
    }

    double bolish() {
        if (b != 0) {
            return (double) a / b;
        } else {
            System.out.println("0 ga bo‘lish mumkin emas!");
            return 0;
        }
    }

    public static void main(String[] args) {
        HisobKitob h = new HisobKitob(10, 5);
        System.out.println("Qo‘shish: " + h.qoshish());
        System.out.println("Ayirish: " + h.ayirish());
        System.out.println("Ko‘paytirish: " + h.kopaytirish());
        System.out.println("Bo‘lish: " + h.bolish());
    }
}
*/

/*
class Mijoz {
    String ism;
    String familiya;
    String hisobRaqam;

    Mijoz(String ism, String familiya, String hisobRaqam) {
        this.ism = ism;
        this.familiya = familiya;
        this.hisobRaqam = hisobRaqam;
    }

    void info() {
        System.out.println("Mijoz: " + ism + " " + familiya + ", Hisob raqami: " + hisobRaqam);
    }

    public static void main(String[] args) {
        Mijoz m1 = new Mijoz("Jamshid", "Karimov", "9860190101594942");
        m1.info();
    }
}
*/