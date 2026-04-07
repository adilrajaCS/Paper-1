class Shape {
    void area() {
        System.out.println("Area not defined");
    }
}

// Subclass 1
class Circle extends Shape {
    void area() {
        double r = 3.5;
        System.out.println("Area of Circle = " + (3.14 * r * r));
    }
}

// Subclass 2
class Rectangle extends Shape {
    void area() {
        int l = 4, b = 6;
        System.out.println("Area of Rectangle = " + (l * b));
    }
}

// Subclass 3
class Square extends Shape {
    void area() {
        int side = 5;
        System.out.println("Area of Square = " + (side * side));
    }
}

class Main {
    public static void main(String[] args) {

        Shape s;

        s = new Circle();
        s.area();

        s = new Rectangle();
        s.area();

        s = new Square();
        s.area();
    }
}