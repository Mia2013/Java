class ShapeApp {
	
private Shape shapes[];
    public static void main(String[] args) {

        new ShapeApp().start();

    }

public void start(){
   shapes = new Shape[2];
   shapes[0] = new Circle(10);
   shapes[1] = new Rectangle(5, 10);

    // Circle circle = new Circle(10);
    // Rectangle rect = new Rectangle(5, 10);
    // System.out.println("Circle perimeter: " + circle.perimeter());
    // System.out.println("Rectangle area: " + rect.area());

    for(int i = 0; i< shapes.length; i++){
        System.out.println(shapes[i].area());
        System.out.println(shapes[i].perimeter());
    }
}
	
}


