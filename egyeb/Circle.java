class Circle extends  Shape{
   private double radius;

    public Circle(double  radius){
        // this.radius = radius;
        this(radius, 0,0);
    }
    public Circle(double  radius, double x, double  y){
        this.radius = radius;
        this.x = x;
        this.y = y;
    }

    public double perimeter(){
        return  2* radius * Math.PI;
    }
    public double area(){
        return  radius* radius * Math.PI;
    }


}