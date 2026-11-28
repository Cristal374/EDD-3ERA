package edd_eva2;

public class EVA3_1_ORDENAMIENTOS {

    // Operaciones pasadas= encuentras el mas pequeño y lo acomadas al inicio 

    public static void main(String[] args) {
        int[] original, selection, bubble, quick;
        long ini, fin, tiempo;
        System.out.println(" <<<<<<<<ARREGLO INICIAL>>>>>>> ");
        original = new int[1000000];
        Llenar(original);
        imprimir(original);
            //Ordenamientos
        //Selection SORT 
        System.out.println(" <<<<<<<<SELECCION SORT>>>>>>> ");
        selection = copiar(original);
        ini = System.nanoTime();
        selectionSort(selection);
        fin = System.nanoTime();
        imprimir(selection);
        tiempo = fin - ini; //verficar si esta bien porque puede estar mal ordenado 
        System.out.println(" Selection sort=  " + tiempo);

        //Selection Bubble 
        System.out.println(" <<<<<<<<SELECCION BUBBLE >>>>>>>>>>>>>");
        bubble = copiar(original);
        ini = System.nanoTime();
        bubbleSort(bubble);
        fin = System.nanoTime();
        imprimir(bubble);
        tiempo = fin - ini; //verficar si esta bien porque puede estar mal ordenado 
        System.out.println(" Selection sort=  " + tiempo);
         // Selection quick
        System.out.println(" <<<<<<<< QUICK SORT >>>>>>>>");
        quick = copiar(original);
        ini = System.nanoTime();
        quickSort(quick);
        fin = System.nanoTime();
        imprimir(quick);

        tiempo = fin - ini;
        System.out.println(" Quick sort = " + tiempo);
    }
 
    public static void Llenar(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) { // se encarga de llenarlos de manera ale
            arreglo[i] = (int) (Math.random() * 100);
        }
    }

    public static void imprimir(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {    // Se encarga de mostrar los elementos del arreglo 
            System.out.println("[" + i + "] = " + arreglo[i]);
        }
    }

    public static int[] copiar(int[] arreglo) {
        int[] copia = new int[arreglo.length];     //  recibe el arreglo original

        for (int i = 0; i < arreglo.length; i++) {
            copia[i] = arreglo[i];
        }

        return copia;
    }

    // O n2
    public static void selectionSort(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {//paasadas llega al menor elemento 
            int min = i;
            for (int j = i + 1; j < arreglo.length; j++) {
          //empieza en uno despues de la i, por eso es i + 1

                if (arreglo[min] > arreglo[j]) {
                    min = j;// encontramos nuestro valor y se vuelve el mas pequeño 
                }                //Intercambiar valores 
                int temp = arreglo[min];
                arreglo[min] = arreglo[i];// Se intercambia valor de i por el valor minimo al encontrarlo 
                arreglo[i] = temp;
            }
        }
    }    //  

    public static void insertionSort(int[] arreglo) {
        int insP;
        int prev;
        for (int i = 1; i < arreglo.length; i++) {
            insP = arreglo[i];
            prev = i - 1;// previo crea el segundo for ( al reves) 
            // tenemos inset poin que es el q muev nuetro arreglo con swap
         /*
        
             */

            while (insP >= 0 && arreglo[prev] > insP) {
                arreglo[+1] = arreglo[prev];
            }
            arreglo[prev + 1] = i;

        }
    }

    public static void bubbleSort(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]);
                int temp = arreglo[j];
                arreglo[j] = arreglo[j + 1];
                arreglo[j + 1] = temp;

            }

        }

    }
    public static void quickSort(int [] arreglo ){
    quickSortRec(arreglo, 0, arreglo.length - 1);

}
  private static void quickSortRec(int[] arreglo, int ini, int fin){
        if (ini >= fin) {
            return;
        }
        int pivote = arreglo[ini];
        int small = ini;
        int big = fin;

        while (small < big) {
            while (small < big && arreglo[big] >= pivote) {
                big--;
            }
            while (small < big && arreglo[small] <= pivote) {
                small++;
            }
            if (small < big) {
                int temp = arreglo[small];
                arreglo[small] = arreglo[big];
                arreglo[big] = temp;
            }
        }
        arreglo[ini] = arreglo[small];
        arreglo[small] = pivote;

        quickSortRec(arreglo, ini, small - 1);
        quickSortRec(arreglo, small + 1, fin);

    }
     //private void quickSortRec(int[] arreglo, int ini, int foin ){
    // DETENER LA  RECURSIVIDAD 
// E legir el pivote ( diapositivas ---> primer elemento)
    // Dos indices 
           /*
     TOO big --> ciclo que va haccia adelante 
     // busca los mas grandes del pivote 
     TOO SMALL --> ciclo que retrocede 
     byscca el mas pequeño en el´pivote 
     */
    /*
     AAi no se han cruzado (too big y too small ) se intercambian
     / se repite todo el ´proces
     / si se han cruzado 
     // intercambian con pivote small 
     too small es el nuevo puvote 
     //LLAMADAS RECURSIVAS A CADA PARTE  A IZQ  Y DER DEL PIVOTE 
     quickSortRec(arreglo, arreglo.length - 1); IZQUIERDA
     quickSortRec(arreglo, pivote +1, fin ) 
     */

}

