package SumCalculator;

public class Main {
    public static void main(String[] args) {
        SimpleCalculator calculator = new SimpleCalculator();
        calculator.setFirstnumber(6);
        calculator.setSecondnumber(5);

        System.out.println("Sum: "+calculator.getAdditionResult());
        System.out.println("Difference: "+calculator.getSubtractionResult());
        System.out.println("Multiply: "+calculator.getMultiplicationResult());
        System.out.println("Divide: "+calculator.getDivisionResult());
    }
    
}
