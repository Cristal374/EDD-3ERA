
package edd_eva2;

import java.util.Scanner;

public class EVA3_2_BUSQUEDA_BINARIA {
     public static void main ( String  [] args) { 
         
    int[] arreglo = new int [50]; 
    llenar(arreglo);
    System.out.println("<----------- ARREGLO ORIGINAL ----------->");
    imprimir(arreglo);
    selectionSort(arreglo);
    System.out.println("<----------- ARREGLO ORDENADO ----------->");
    imprimir(arreglo);
    Scanner captu = new Scanner(System.in);
    System.out.println(" ¿Que valor buscas? ");
    int valor = captu.nextInt();
    System.out.println("Valor en la posicion: " + busquedaBinaria(arreglo, valor));
     }
     
    // <-----------------------------------------------------------------> 
       public static void llenar (int [] arreglo){
       for (int i = 0; i < arreglo.length; i++) { 
        arreglo[i] = (int)(Math.random() * 100);  
    }
}
        public static void imprimir (int [] arreglo){
        for (int i = 0; i < arreglo.length; i++) {   
       System.out.println("[" + i + "] = " + arreglo[i]); 
          }
   }   
 
        public static int [] copiar (int [] arreglo){  
       int[] copia = new int[arreglo.length];    

        for (int i = 0; i < arreglo.length; i++)   {
        copia[i] = arreglo[i];
    }
    
    return copia;
     }   
     //<----------------------------------------------------------------->
      public static void selectionSort(int[] arreglo) {
            for (int i = 0; i < arreglo.length - 1; i++) {
            int min = i;

          for (int j = i + 1; j < arreglo.length; j++) {
            if (arreglo[min] > arreglo[j]) {
                min = j;
            }
        }
            int temp = arreglo[min];
            arreglo[min] = arreglo[i];
            arreglo[i] = temp;
    }
}  
        //<----------------------------------------------------------------->
       /*
        Busqueda Binaria 
        O (logn)
        */
        public static int busquedaBinaria(int[] arreglo, int valor){
           return busquedaBinariaRecu( arreglo, valor, 0, arreglo.length-1);
        }
        private static int  busquedaBinariaRecu(int [] arreglo, int valor, int ini, int fin ){
            int mitad = ini +((fin-ini)/2);
            int posicion = -1; // -1 indica que no se encontro el valor 
            if (ini <= fin){ // detener recursividad
                
                //Busqueda Binaria
                if(valor > arreglo[mitad]){// Se busca por la derecha 
                posicion = busquedaBinariaRecu(arreglo, valor, mitad + 1, fin);
                
                }else if (valor < arreglo[mitad]) // No se encontro por la derecha, se busca por izquierda
                    posicion=  busquedaBinariaRecu( arreglo, valor, ini, mitad -1);
            }else // Se encontro el valor 
                    posicion = mitad;
            
                    return posicion;
            }
        }



