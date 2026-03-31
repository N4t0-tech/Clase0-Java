// Auto examen de datos primitivos y wrapper classes
import java.util.Scanner;
// Menú para mostrar tipos de datos primitivos y wrapper classes, además de permitir ingresar datos por teclado
public class MenuVariables {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ DE VARIABLES ===");
            System.out.println("1. Tipos Primitivos");
            System.out.println("2. Wrapper Classes");
            System.out.println("3. Salir");
            System.out.println("4. Ingresar tipos de datos");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    mostrarPrimitivos();
                    break;
                case 2:
                    mostrarWrappers();
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                case 4:
                    ingresardatos(scanner);
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 3);

        scanner.close();
    }
// Método para ingresar datos por teclado y mostrarlos
    public static void ingresardatos(Scanner scanner) {
        System.out.println("\n--- INGRESAR TIPOS DE DATOS ---");

        System.out.print("Ingrese un byte: ");
        byte b = scanner.nextByte();

        System.out.print("Ingrese un short: ");
        short s = scanner.nextShort();

        System.out.print("Ingrese un int: ");
        int i = scanner.nextInt();

        System.out.print("Ingrese un long: ");
        long l = scanner.nextLong();

        System.out.print("Ingrese un float: ");
        float f = scanner.nextFloat();

        System.out.print("Ingrese un double: ");
        double d = scanner.nextDouble();

        System.out.print("Ingrese un char: ");
        char c = scanner.next().charAt(0);

        System.out.print("Ingrese un boolean (true/false): ");
        boolean bool = scanner.nextBoolean();

        System.out.println("\nDatos ingresados:");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);
    }
// Método para mostrar tipos de datos primitivos con explicación
    public static void mostrarPrimitivos() {
        System.out.println("\n--- TIPOS PRIMITIVOS ---");

        byte b = 127;
        short s = 32000;
        int i = 100000;
        long l = 10000000000L;

        float f = 3.14f;
        double d = 3.1415926535;

        char c = 'A';
        boolean bool = true;

        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);

        System.out.println("float: " + f);
        System.out.println("double: " + d);

        System.out.println("char: " + c);
        System.out.println("boolean: " + bool);

        // Explicación
        System.out.println("\nExplicación:");
        System.out.println("byte, short, int, long → números enteros");
        System.out.println("float, double → números decimales");
        System.out.println("char → un solo carácter");
        System.out.println("boolean → true o false");
    }
// Método para mostrar wrapper classes con explicación
        public static void mostrarWrappers() {
        System.out.println("\n--- WRAPPER CLASSES ---");

        Byte b = 127;
        Short s = 32000;
        Integer i = 100000;
        Long l = 10000000000L;

        Float f = 3.14f;
        Double d = 3.1415926535;

        Character c = 'A';
        Boolean bool = true;

        System.out.println("Byte: " + b);
        System.out.println("Short: " + s);
        System.out.println("Integer: " + i);
        System.out.println("Long: " + l);

        System.out.println("Float: " + f);
        System.out.println("Double: " + d);

        System.out.println("Character: " + c);
        System.out.println("Boolean: " + bool);

        // Explicación
        System.out.println("\nExplicación:");
        System.out.println("Los Wrapper son versiones OBJETO de los tipos primitivos");
        System.out.println("Permiten usar métodos y trabajar con colecciones");
        System.out.println("Ejemplo: Integer.parseInt(\"123\")");
    }
}