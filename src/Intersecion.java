public class Intersecion {
    public void sort(int[] array, boolean asc) {
        int interacciones = 0, cambios = 0, comparaciones = 0;
        //Ordenamiento ascendente
        for (int i = 1; i < array.length; i++) {

            System.out.print("Interacción " + i + ": ");
            int aux = array[i];
            int j = i - 1;
            interacciones++;
            if (asc) {
                while (j >= 0){
                    comparaciones++;
                    System.out.print('(');
                    for (int x = 0; x < array.length; x++) {
                        System.out.print(array[x]);
                        if (x < array.length - 1) {
                        System.out.print(", ");
                        }
                    }
                    System.out.print(')');
                    System.out.print("    j = " + j +"    i = " + i + "   [j]= " + array[j] + "   [i]= " + array[i]);
                    if (array[j] > aux) {
                        cambios++;
                        int auxx = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = auxx;
                        j--;
                        System.out.println("    cambio= si");
                    } else {
                        System.out.println("    cambio= no");
                        break;
                    }
                }
            } else {
                while (j >= 0){
                    comparaciones++;
                    System.out.print('(');
                    for (int x = 0; x < array.length; x++) {
                        System.out.print(array[x]);
                        if (x < array.length - 1) {
                        System.out.print(", ");
                        }
                    }
                    System.out.print(')');
                    System.out.print("    j = " + j +"    i = " + i + "   [j]= " + array[j] + "   [i]= " + array[i]);
                    if (array[j] < aux) {
                        cambios++;
                        int auxx = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = auxx;
                        j--;
                        System.out.println("    cambio= si");
                    }else{
                        System.out.println("    cambio= no");
                        break;
                    }
                }
                array[j + 1] = aux;
                
            }
        }
        System.out.println("Interacciones: " + interacciones);
        System.out.println("Cambios: " + cambios);
        System.out.println("Comparaciones: " + comparaciones);
    }

}
