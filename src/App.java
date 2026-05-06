import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        int [] array = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};
        int opcion = 0;
        Scanner entrada = new Scanner(System.in);
        while (opcion !=2){
            System.out.println("=== Menú ===");
            System.out.println("1.Ejecutar Ordanamientos");
            System.out.println("2. Salir");
            System.out.print("Ingrese su opción: ");
            opcion = entrada.nextInt();
            
            if (opcion == 1){
                System.out.println("=== Tipos de ordenamiento ===");
                System.out.println("1. Ordenamiento Inserción");
                System.out.println("2. Ordenamiento Shell");
                System.out.print("Ingrese su opción: ");
                int tipo = entrada.nextInt();

                System.out.println("1. Ordenamiento ascendente");
                System.out.println("2. Ordenamiento descendente");
                boolean asc = true;
                System.out.print("Ingrese su opción: ");
                int orden = entrada.nextInt();
                if (orden == 1){
                    asc = true;
                }else if (orden == 2){
                    asc = false;
                }else{
                    System.out.println("Opción invalida. Ingrese una opción válida(1 o 2).");
                }
    
                int[] copia = array.clone();
                System.out.print("Arreglo original: (");
                for (int i = 0; i < copia.length; i++) {
                    System.out.print(copia[i]);
                    if (i < copia.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println(')'); // Imprimir una nueva línea después del arreglo
                
                if (tipo == 1){
                Intersecion intersecion = new Intersecion();
                intersecion.sort(copia, asc);
                }else if (tipo == 2){
                    Shell shell = new Shell();
                    shell.sort(copia, asc);
                }else{
                    System.out.println("Opción invalida. Ingrese una opción válida(1 o 2).");
                }

                
                System.out.print("Arreglo Ordenado: (");
                for (int i = 0; i < copia.length; i++) {
                    System.out.print(copia[i]);
                    if (i < copia.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println(')'); // Imprimir una nueva línea después del arreglo


                
            }else if (opcion == 2){
                System.out.println("Saliendo del programa");
            }else{
                System.out.println("Opción invalida. Ingrese una opción válida(1 o 2).");
            }
        }
     }
}
