class number4
{
    public static void main()
    {
        number4 obj=new number4();
        obj.square(49);
        obj.absolute(-2);
    }
    void square(double a)
    {
        double s= Math.sqrt(a);
        System.out.println("Square is: " + s);
    }
    void absolute(int b)
    {
        int ab=Math.abs(b);
        System.out.println("absolute value: " + ab);
    }
}