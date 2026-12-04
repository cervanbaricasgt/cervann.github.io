import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
    //     int threeDim[][][] = { 
    //      {{10,20},
    //     {30,40}},
    //     {{50,60},
    //     {70,80}}

    //     };
    //     for(int l= 0;l<threeDim.length;l++)
    //     { System.out.println("Layers..." + l);
    //     for(int r=0;r<threeDim[l].length; r++)
    //     {for(int c=0;c<threeDim[r].length; c++)
    //         System.out.println("threeDim ["+l+"]["+r+"]["+c+"]:" + threeDim[l][r][c]);
    //         System.out.println("");

    //     }
    // }

        Scanner scANNER = new Scanner(System.in);
        char choice;

        do {
            int[][][] element = new int[2][2][2];
            int total = 0;
            System.out.println("Enter the values for 3D Array:");
            for (int l = 0;l < 2; l++) {
                System.out.println("\nLayer[" + l + "]:");
                for (int r = 0; r < 2; r++) {
                    for (int c = 0; c < 2; c++) {
                        System.out.print("Element[" + l + "][" + r + "][" + c + "]: ");
                        element[l][r][c] = scANNER.nextInt();
                        total += element[l][r][c];
                    }
                }
            }

            System.out.println("\nArray has 8 number of elements.");
            System.out.println("The total is: " + total);

            System.out.print("\nDo you want to try again? [Yes/No]: ");
            choice = scANNER.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');
        
        

        
    }


        }

    

