import java.util.Scanner;
public class SquareOfAsterisks {
    public static void SquareOfAsterisks(int side) {

        for(int row = 1; row <= side; row++) {

            for(int column = 1; column <= side; column++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public  static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("ENter the sided of the Squre: ");
        int side = input.nextInt();
        squareOfAsterisks(side);
    }

    private static void squareOfAsterisks(int side) {
    }
}
}
