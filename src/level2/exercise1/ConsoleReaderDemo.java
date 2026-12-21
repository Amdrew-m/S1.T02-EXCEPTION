package level2.exercise1;

public class ConsoleReaderDemo {

    public static void run(){
        int age = ConsoleReader.readInt("Introduce tu edad: ");
        System.out.println("Edad: " + age);

        byte floor = ConsoleReader.readByte("Introduce la planta: ");
        System.out.println("Planta: " + floor);

        float height = ConsoleReader.readFloat("Introduce la altura: ");
        System.out.println("Altura: " + height);

        double price = ConsoleReader.readDouble("Introduce el precio: ");
        System.out.println("Precio: " +price + "€");

        boolean answer = ConsoleReader.readYesNo("¿ Desea continuar? (s/n): ");
        System.out.println("La respuesta es: " + answer );

        char option = ConsoleReader.readChar("Elige una opcion (a,b c o 1,2,3): ");
        System.out.println("Opcion elegida: " + option);

        String phrase = ConsoleReader.readString("Ingresa una frase: ");
        System.out.println("La frase es: " + phrase);




    }




}
