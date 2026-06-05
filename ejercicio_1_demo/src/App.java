import java.util.HashSet;
import java.util.Scanner;

//Rama errores
public class App {
    public static void main(String[] args)  {
        Scanner scanner= new Scanner(System.in);
        HashSet<Integer> numeros= new HashSet<>();
    
        while(numeros.size() < 5){ // con esto me va a pedir 5 numeros(es su tamaño)
            System.out.print("Introduce un número diferente: ");
            int num=Integer.parseInt(scanner.nextLine());
            if(!numeros.add(num)){
                System.out.print("Número ya esta en la lista. Introduce otro: ");
            }// Esto realmente no haria falta porque el HashSet no admite repetidos 
            // por lo que me pediria numero de nuevo directamente.
            numeros.add(num);//Va a añadir el numero a la lista de HashSet 
        }
        int suma=0;
        for (int n:numeros){ //es un for each, que recorre todos los numeros del HashSet
            suma += n; // hacemos la suma de los n numeros
        }
        System.out.println("Números almacenados: " + numeros);
        System.out.println("Cantidad real de números: " + numeros.size());
        System.out.println("Suma Total : " + suma);

        scanner.close();
    }
}
