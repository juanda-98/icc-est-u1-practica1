public class Shell {
    public void sort(int[] array, boolean asc) {
        int interacciones = 0, cambios = 0, comparaciones = 0;


        for (int gap = array.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < array.length; i++) {
                int aux = array[i];
                int j = i;
                interacciones++;
                System.out.print("Interacción " + interacciones  + ":");

                while (j >= gap){
                    comparaciones++;
                    System.out.print('(');
                    for (int x = 0; x < array.length; x++) {
                        System.out.print(array[x]);
                        if (x < array.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.print(')');
                    System.out.print("    j = " + (j-gap) +"    i = " + i + "   [j-gap]= " + array[j-gap] + "   [i]= " + array[i]);
                    if (asc) {
                        if (array[j - gap] > aux) {
                            cambios++;
                            array[j] = array[j - gap];
                            j -= gap;
                            System.out.println("    cambio= si");
                        } else {
                            System.out.println("    cambio= no");
                            break;
                        }
                    } else {
                        if (array[j - gap] < aux) {
                            cambios++;
                            array[j] = array[j - gap];
                            j -= gap;
                            System.out.println("    cambio= si");
                        } else {
                            System.out.println("    cambio= no");
                            break;
                        }
                    }
                }

                array[j] = aux;
            }
        }
        System.out.println("Interacciones: " + interacciones);
        System.out.println("Cambios: " + cambios);
        System.out.println("Comparaciones: " + comparaciones);
    }
}