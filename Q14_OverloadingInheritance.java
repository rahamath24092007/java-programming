class Shape {

    void draw() {
        System.out.println("Drawing a general shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class Renderer {

    // Overloaded method 1
    void render(Shape shape) {
        System.out.println("Rendering Shape");
        shape.draw();
    }

    // Overloaded method 2
    void render(Circle circle) {
        System.out.println("Rendering Circle");
        circle.draw();
    }

    // Overloaded method 3
    void render(Rectangle rectangle) {
        System.out.println("Rendering Rectangle");
        rectangle.draw();
    }
}

class Q14_OverloadingInheritance {

    public static void main(String[] args) {

        Renderer renderer = new Renderer();

        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();

        Shape shape1 = circle;
        Shape shape2 = rectangle;

        System.out.println("Using Shape reference:");
        renderer.render(shape1);
        renderer.render(shape2);

        System.out.println("\nUsing child references:");
        renderer.render(circle);
        renderer.render(rectangle);
    }
}