//TRY this code...
import java.util.Scanner;
public class GradeComputation {
    //Method 1 getAverage()
    public static double getAverage(double gr1, double gr2, double gr3 )
    {
        double ave = (gr1+gr2+gr3)/3;
        return ave;
    }
    //Method 2 getRemarks()
    public static String getRemarks(double ave)
    {
        if (ave>=60){
            return "Passed";
        }
        else{
            return "Failed";
        }
    }
    //Method 3 displayResult()
    public static void displayResult(double tempAve)
    {
        double a = tempAve;
        String remarks = getRemarks(a);
        System.out.println("Average is "+ a);
        System.out.println("Remarks is "+ remarks);
    }
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter grade 1: ");
        double grade1 = input.nextDouble();
        System.out.println("Enter grade 2: ");
        double grade2 = input.nextDouble();
        System.out.println("Enter grade 3: ");
        double grade3 = input.nextDouble();
        double a = getAverage(grade1,grade2,grade3);
        //getRemarks(a);
        displayResult(a);
    }
}