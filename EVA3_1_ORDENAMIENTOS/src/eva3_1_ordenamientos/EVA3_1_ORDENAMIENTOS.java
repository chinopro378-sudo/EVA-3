
package eva3_1_ordenamientos;

/**
 *
 * @author chino
 */
public class EVA3_1_ORDENAMIENTOS {
    public static void main(String[] args) {
        int[] original, selection;
        original = new int[10];
        //llenamos el arreglo
        llenar(original);
        System.out.println("+++++++++++++ARRREGLO ORIGINAL++++++++++++++");
        imprimir(original);
        System.out.println("+++++++++++++SELECTION SORT+++++++++++++++++");
        selection = copiar(original);
        long ini = System.nanoTime();
        selectionSort(selection);
        long fin= System.nanoTime();
        long tiempo = fin -ini;
        imprimir(selection);
        System.out.println(tiempo);
        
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
    
    public static int[]copiar(int[] arreglo){
        int resu[]=new int[arreglo.length];
        for(int i=0; i< arreglo.length; i++){
            resu[i] = arreglo[i];
        }
        return resu;
    }
    //metodos de ordenamiento 
    // selection sort
    //O(N2)
    //O(N2) COMPARA MÁS
    //O(N) INTERCAMBIA MENOS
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
    
    
    public static void insertionSort(int[]arreglo){
         for (int i = 0; i < arreglo.length - 1; i++) {
        int min = i; 
        for (int j = i + 1; j < arreglo.length; j++) {
            if (arreglo[j] < arreglo[min]) {
                min = j;
            }
        }
        
        // Intercambio o Swap
        int temp = arreglo[min];
        arreglo[min] = arreglo[i];
        arreglo[i] = temp;
        }
    }
    
   //el peor de todos
    //o(n2)
    //TIENE LO PEOR DE LOS ANTERIORRES 
    //COMPARA MUCHO 
    //INTERCANBIA MUCHO
    //TENTADOR: ES EL MAS SENCILLO
    public static void bubbleSort(int[]arreglo){
         for(int i=0; i< arreglo.length; i++){//controlas las pasadas
              for(int j = 0 ; j < arreglo.length-1; j++ ){
                  if(arreglo[j]> arreglo[j+1]){   //O(n2) COMPARACIONES
                      int temp = arreglo[j];      //O (n2) CAMBIOS
                      arreglo[j] = arreglo[j+1];
                      arreglo [j+1] = temp;       
                  }
              }
         }
    }
    
    public static void quickSort(int[]arreglo){
    quickSortRec(arreglo,1,1);
    
    }
    public static void quickSortRec(int []arreglo,int ini,int fin){
    if (ini >= fin) {
        return;
    }
    
    // SELECCIONAR PIVOTE ---- TOMAMOS EL PRIMER ELEMENTO 
    int pivote = arreglo[ini];
    int i = ini + 1;
    int j = fin;
    
    // UN CICLO QUE SE REPITA MIENTRAS LOS INDICES NO SE CRUCEN 
    while (i <= j) {
        // Buscar elementos más grandes que el pivote desde la izquierda
        while (i <= j && arreglo[i] <= pivote) {
            i++;
        }
        
        // Buscar elementos más pequeños (o iguales) que el pivote desde la derecha
        while (i <= j && arreglo[j] > pivote) {
            j--;
        }
        
        // Si los índices no se han cruzado, intercambiamos los elementos
        if (i < j) {
            int aux = arreglo[i];
            arreglo[i] = arreglo[j];
            arreglo[j] = aux;
            i++;
            j--;
        }
    }
    
    // Colocar el pivote en su posición final correcta (intercambiando con la posición 'j')
    int aux = arreglo[ini];
    arreglo[ini] = arreglo[j];
    arreglo[j] = aux;
    
    // Llamadas recursivas para ordenar la parte izquierda y la parte derecha del pivote
    quickSortRec(arreglo, ini, j - 1);
    quickSortRec(arreglo, j + 1, fin);
}
    
    
    
    //UN CICLO QUE BUSCA LOS MAS PEQUEÑO 
    //SI NO SE CRUZAN, PERO SE DETUVIERON 
    //INTERCAMBIAN 
    //SI SEE CRUZAN 
    //INTERCAMBIAR SMALL CON PRIVOTE --- SMALL ES NUEVO PIVOTE 
    //TERMINAR CICLO PRINCIPAL 
    //LLAMADAS (2 IZQ Y DER DE PIVOTE) RECURSIVAS 
    }
