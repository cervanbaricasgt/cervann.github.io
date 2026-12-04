import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
       int nums[] = new int[3];
       float grades[] = {90.00f,89.00f,65.00f};
       boolean[] choices = {true,false};

       //Traverse the Array nanme Grades
       for(int ctr=0;ctr<grades.length;++ctr) {
        System.out.println("Grades [" + ctr + "]:"+ grades[ctr]);

        }
        //Input grades using SCanner class
       Scanner input = new Scanner(System.in);
        System.out.println("Type Grades:");
        for(int ctr =0;ctr<grades.length;++ctr) {
            grades[ctr] = input.nextInt();

        }

        //Output the Grades
        System.out.println("Here are the grades........");
        for(int ctr =0;ctr<grades.length;++ctr) {
        System.out.println("Grades [" + ctr + "]:"+ grades[ctr]);
        }

        //2dimensional Array
        int matrix[][] = new int[3][3];
        int matrix1[][] = {{1,2,3},
                          {4,5,6},
                          {7,8,9} };
        for(int r=0;r<matrix1.length;r++) {
            for(int c=0;c<matrix1[r].length;c++) {
                System.out.printf("%10d",matrix1[r][c]);
        }
    
            System.out.println("\n");                                

    }
        //Average Grade
        float sum = 0;

        for(int ctr=0;ctr<grades.length;ctr++) {
                sum += grades[ctr];               
        }        
        float avg = sum / grades.length;
        System.out.println("Grade Average: " + avg);
        


}
}


