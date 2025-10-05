interface Renderer {
    String render(String shapeName);
}

class VectorRenderer implements Renderer {
    @Override
    public String render(String shapeName) {
        return "Drawing " + shapeName + " as vector";
    }
}

class RasterRenderer implements Renderer {
    @Override
    public String render(String shapeName) {
        return "Drawing " + shapeName + " as pixels";
    }
}

abstract class Shape {
    protected final Renderer renderer;

    protected Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    public abstract String draw();
}

class Circle extends Shape {
    public Circle(Renderer renderer) {
        super(renderer);
    }

    @Override
    public String draw() {
        return renderer.render("Circle");
    }
}

class Square extends Shape {
    public Square(Renderer renderer) {
        super(renderer);
    }

    @Override
    public String draw() {
        return renderer.render("Square");
    }
}

public class BridgeDemo {
    public static void main(String[] args) {
        Shape vectorCircle = new Circle(new VectorRenderer());
        Shape rasterCircle = new Circle(new RasterRenderer());
        Shape vectorSquare = new Square(new VectorRenderer());
        Shape rasterSquare = new Square(new RasterRenderer());

        System.out.println(vectorCircle.draw());
        System.out.println(rasterCircle.draw());
        System.out.println(vectorSquare.draw());
        System.out.println(rasterSquare.draw());
    }
}


