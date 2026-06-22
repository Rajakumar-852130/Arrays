
import java.util.Scanner;

public class ArrayCc {

    public static void main(String args[]) {


        // int marks[] = new int[50];    declaration and memory allocation


        // int numbers[] = { 2,5, 6, 7,}; declaration and initialization

        // String fruits[] = { "mango" , " raja ", "riya"}; declaration and initialization

        int marks[] = new int[100];


        System.out.println("Enter the marks for physics, chemistry, and biology:");
        Scanner sc = new Scanner(System.in);
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("phy" + marks[0]);
        System.out.println("chem" + marks[1]);
        System.out.println("bio" + marks[2]);






        System.out.println("length of array" + marks.length);

        // marks[2] = 99;  updating the value of marks[2] to 99




        //  marks[2] =  marks[2] + 1; incrementing the value of marks[2] by 1
        // System.out.println("bio" + marks[2]);

         

        int percentage = (marks[0] + marks[1] + marks[2]) / 3;

        System.out.println("percentage" + percentage);
        
    }
     
}
