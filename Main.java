import java.util.Scanner;
public class Main {

    //while loop = repeat some code forever
    //             while some condition remains true
    //             if the condition is no longer true then we skip through while loop and go through the program



    public static void main(String[] args){

       Scanner scanner = new Scanner(System.in);

       String name = "";


       while(name.isEmpty()){

          System.out.print("Enter your name:");
          name = scanner.nextLine();
      }

      System.out.println("Hello" + name);

       scanner.close();


    }
}
