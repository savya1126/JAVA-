package Wall_Area;

public class Main {
    public static void main(String[] args) {

    Wall wall = new Wall(5,4);
    System.out.println("area: "+wall.getArea());

    wall.setheight(4);
    wall.setwidth(5);
    System.out.println("Area: "+wall.getArea());

    }


}
