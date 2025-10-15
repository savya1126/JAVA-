package SumCalculator;
public class SimpleCalculator {
   
    private double Firstnumber;
    private  double Secondnumber;

    public double getFirstnumber()
    {
		return this.Firstnumber;
	}

    public void setFirstnumber(double Firstnumber) {
		this.Firstnumber = Firstnumber;
	}

	public double getSecondnumber() {
		return this.Secondnumber;
	}

	public void setSecondnumber(double Secondnumber) {
		this.Secondnumber = Secondnumber;
	}

	public double getAdditionResult()
	{
		double sum = Firstnumber + Secondnumber;
		return sum;
	}

	public double getSubtractionResult()
	{
		double difference = Firstnumber - Secondnumber;
		return difference;
	}

	public double getMultiplicationResult()
	{
		double multipy = Firstnumber * Secondnumber;
		return multipy;
	}

	public double getDivisionResult()
	{
		if(Secondnumber == 0)
		{
			return 0;
		}
		else{
			double divide = Firstnumber / Secondnumber;
			return divide;
		}
	}
   
    
}
