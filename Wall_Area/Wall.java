package Wall_Area;

public class Wall {
    private double width;
    private double height;

    public  Wall(){
        System.out.println("Area calculator:");
        this.height = height;
        this.width = width;
    }

    public Wall(double width , double height)
    {
        if(width < 0 && height < 0)
        {
            width = 0;
            height = 0;
        }
        else{
            width = this.width;
            height = this.height;
        }
    }

    public double getwidth(){
        return this.width;
    }

    public void setwidth(double width)
    {
        this.width = width;
    }

    public double getheight()
    {
        return this.height;
    }

    public void setheight(double height)
    {
        this.height = height;
    }

    public double getArea()
    {
        return height * width;
    }
}
