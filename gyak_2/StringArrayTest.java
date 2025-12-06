

class StringArrayTestApp{


    public static void main(String[] args){
        new StringArrayTestApp().start();
    }

    public void start(){
String world = "glédkg";
String fkflkf = new String("bármi");

    Boolean equdslvd = world.equals(fkflkf);
    System.out.println(equdslvd+world);
    System.out.println(fkflkf.hashCode());


    System.out.println(fkflkf.toLowerCase());
    System.out.println(fkflkf.toUpperCase());
    System.out.println(new StringBuilder(fkflkf).reverse());
    System.out.println(new StringBuilder(fkflkf).reverse().toString().toUpperCase());

    System.out.println(fkflkf.charAt(3));
    String[] edijhgkj = {"fggg" };
    String[] cars = {"Volvo", "BMW", "Ford", null};

    System.out.println(cars[0]);
    for(int i = 0; i < cars.length; i++){
        System.out.println(cars[i]);
    }

    var x1 = new Event("koncert", "gigh", 12);
    System.out.println(x1);
    }
}