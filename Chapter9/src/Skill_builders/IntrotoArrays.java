package Skill_builders;

import java.text.DecimalFormat;

public class IntrotoArrays 
{
	public static void main(String[] args)
	{
		DecimalFormat dc = new DecimalFormat("0.00");
		
		int[] scores = {82, 75, 92, 86, 57, 69, 99};
	
		int total = 0;
		
		
		for(int i = 0; i < scores.length; i++)
		{
			
			total = total + scores[i];
			
		}
		double Avg = (double)total/scores.length;
		System.out.println("Average = " +dc.format(Avg));
		System.out.println("Total =" +total);
		
		
	}
}





