public class Main {
    public static void main(String[] args) {
        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        Shape circle1 = new Circle(5, 5, 10, vector);
        Shape circle2 = new Circle(3, 7, 5, raster);

        circle1.draw();
        circle2.draw();
    }
}
