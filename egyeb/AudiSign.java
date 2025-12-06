class AudiSign {
    private Circle logo [];

    public AudiSign(){
        // logo = new Circle[4];
        // logo[0] = new Circle(5, 0,0);
        // logo[1] = new Circle(5, 8,0);
        // logo[2] = new Circle(5, 16,0);
        // logo[3] = new Circle(5, 24,0);

        for(int i = 0; i< logo.length; i++){
            logo[i] = new Circle(5, i*8,0);
        }
    }

    public void display(){
        System.out.println("Audi logo");
    }

}