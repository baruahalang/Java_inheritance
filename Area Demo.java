//name:Alongkita baruah roll no. 62//
class AreaDemo
{
    void area(int length, int breadth)
    {
        int result = length * breadth;
        System.out.println("Area of rectangle = " + result);
    }

    void area(double r)
    {
        double result = 3.14 * r * r;
        System.out.println("Area of circle = " + result);
    }

    public static void main(String args[])
    {
        AreaDemo ob = new AreaDemo();

        ob.area(10, 5);
        ob.area(7.0);
    }
}
// Area of rectangle = 50
Area of circle = 153.86
