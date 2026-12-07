
package eva3_3_busqueda_binaria;

import java.util.Scanner;

public class EVA3_3_BUSQUEDA_BINARIA {

 
    public static void main(String[] args) {
            int[] original, selection;
        original = new int[10];
        //llenamos el arreglo
        llenar(original);
        System.out.println("+++++++++++++ARRREGLO ORIGINAL++++++++++++++");
        imprimir(original);
        System.out.println("+++++++++++++SELECTION SORT+++++++++++++++++");
        imprimir (original);
        //valor
        selectionSort(original);
        imprimir(original);
        Scanner captu = new Scanner(System.in);
        System.out.println("valor a buscar");
        int valor = captu.nextInt();
        System.out.println("valor en posicion " +busquedaBinaria(original,valor));
        
    
    }
    public static void llenar(int[]arreglo ){
        for(int i = 0; i<arreglo.length;i++){
        arreglo[i] = (int)(Math.random()*100);
    }}
    public static void imprimir(int[]arreglo ){
        for(int i = 0; i<arreglo.length;i++){
            System.out.print("[" +arreglo[i]+"]" );
    }
        System.out.println("");
    }
    
       public static void selectionSort(int[]arreglo){
         for(int i=0; i< arreglo.length; i++){//controlas las pasadas //los desordenadas
             int min = i;//cuando empieza,el mas pequeño es el primer elemento esto define min como el mas pequeño
             for(int j = i + 1 ; j < arreglo.length; j++ ){//buscas el valor mas pequeño //este es los valores ya odenados
                 if(arreglo[min] > arreglo[j])//NUEVO MINIMO //comparar el nimino de los desordenados con los ordenadas
                     min = j; // esto pasa las desordenadas a las ordenadas
            }
        //INTERCAMBIO O SWAP
        int temp = arreglo[min];
        arreglo[min] = arreglo[i];
        arreglo[i] = temp;
        }
    }
       public static int busquedaBinaria(int[]arreglo,int valor){
           return busquedaBinariaRecu(arreglo,valor ,0,arreglo.length-1);
       }
       private static int busquedaBinariaRecu(int[]arreglo,int valor ,int ini , int fin){
    int mitad= ini+((fin-ini)/2);
    int posicion = -1;
    if(ini >= fin)
     if(valor > arreglo[mitad]) //no esta buscar lado derecho 
         posicion =busquedaBinariaRecu(arreglo,valor,mitad +1 ,fin);
     else if (valor < arreglo[mitad])
          posicion =  busquedaBinariaRecu(arreglo,valor,ini ,mitad-1);
     else//lo encontre
         posicion = mitad;
       
    return posicion;     
}}
    
    

