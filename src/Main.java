import java.util.Scanner;

public class Main {



    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MineCamp campo = new MineCamp(10,8,8,false);

        boolean boom = false;

        do {
            try {
            System.out.println(campo);
            System.out.println("1. Descubrir celda");
            System.out.println("2. Quitar/Poner bandera");
            System.out.print("Opcion: ");
            int opcion = scanner.nextInt();
            System.out.print("\nFila: ");
            int row = scanner.nextInt();
            System.out.print("\nColumna: ");
            int column = scanner.nextInt();
            switch (opcion) {
                case 1 -> {
                    boom = campo.reveal(row, column);
                }
                case 2 -> {
                    campo.toggleFlag(row,column);
                }
            }
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("Fila y/o columna fuera de rango");
            scanner.nextLine();    
        }

        } while (!boom);

        if (boom) {
            System.out.println(campo);
        }

        
        scanner.close();
 
    }
}
