class Area
{
    void calculateArea(int lenght , int breath)
    {
        int rectangle = lenght * breath;
        System.out.println("Area of rectangle = " + rectangle);
    }
    void calculateArea(double radius)
    {
        double circle = 3.14* radius * radius;
        System.out.println("Area of circle = " + circle);
    }
    void calculateArea(double base , double height )
    {
        double triangle = 0.5f * base * height ;
        System.out.println("Area of triangle = " + triangle);
    }
    public static void main(String[] args) {
        Area obj = new Area();
        obj.calculateArea(2, 3);
        obj.calculateArea(4.0);
        obj.calculateArea(3.0, 3.0);
    }
}