package level2.exercise1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleReader {
    private static final Scanner SCANNER = new Scanner(System.in);




    public static int readInt(String message){

        while (true){

            System.out.println(message);

            try {
                int num = SCANNER.nextInt();
                SCANNER.nextLine();
                return num;

            }catch (InputMismatchException e){
                System.out.println("Error de formato. Vuelve a intentarlo ");
                SCANNER.nextLine();
            }

    }

    }

    public static byte readByte(String message){

        while (true){

            System.out.println(message);

            try {
               byte num = SCANNER.nextByte();
                SCANNER.nextLine();
                return num;
            }catch (InputMismatchException e){

                System.out.println("Error de formato. Vuelve a intentarlo ");
                SCANNER.nextLine();
            }

        }


    }


    public  static float readFloat(String message){

        while (true){
            System.out.println(message);
            try {
              float num =  SCANNER.nextFloat();
                SCANNER.nextLine();
                return num;
            }catch (InputMismatchException e){

                System.out.println("Error de formato. Vuelve a intentarlo ");
                SCANNER.nextLine();
            }

        }

    }

    public static double readDouble(String message){

        while (true){
            System.out.println(message);
            try {
                double num =  SCANNER.nextDouble();
                SCANNER.nextLine();
                return num;
            }catch (InputMismatchException e){

                System.out.println("Error de formato. Vuelve a intentarlo ");
                SCANNER.nextLine();
            }

        }

    }

    public  static boolean readYesNo(String message){

        while (true){

            System.out.println(message);
            String answer = SCANNER.nextLine();
            try {
                if (answer.equals("s")){
                    return true;
                }
                if (answer.equals("n")){
                    return false;
                }else
                    throw new  InvalidInputException("Debes escribir s o n");

            }catch (InvalidInputException e){
                System.out.println("Error: " + e.getMessage());
            }


        }

    }

    public static char readChar(String message){
        while (true){

            System.out.println(message);
            String answer = SCANNER.nextLine();
            try {
                if (answer.length() != 1) {
                    throw new InvalidInputException("Debes escribir un solo caracter");
                }
                    return answer.charAt(0);

            }catch (InvalidInputException e){
                System.out.println("Error: " + e.getMessage());
            }


        }

    }

    public  static  String readString(String message){
        System.out.println(message);
        String phrase = SCANNER.nextLine();
        return phrase;
    }


}
