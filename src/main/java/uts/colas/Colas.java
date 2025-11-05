/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package uts.colas;

import java.util.Scanner;

/**
 *
 * @author killu
 */
public class Colas {

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int op = 0;
        
        Cola miCola = new Cola();
        
        do
        {
            System.out.println("\nMENU COLAS");
            
            System.out.println("1. Asignar tamano de cola");
            System.out.println("2. Insert");
            System.out.println("3. Extract");
            System.out.println("4. Imprimir cola");
            System.out.println("5. Salir");
            
            System.out.print("Seleccione la opcion: ");
            op = sc.nextInt();
            
            System.out.println("");
            
            Opciones(op, sc, miCola);
             
            sc.nextLine();
            System.out.print("\nPRESIONE ENTER PARA CONTINUAR...");
            sc.nextLine();
        }while ( op != 5 );
        
        sc.close();
    }
    static void Opciones(int op, Scanner sc, Cola cola)
    {
        switch (op) 
        {
            case 1:                
                System.out.println("Ingrese el tamano de la cola: ");
                int t = sc.nextInt();
                
                if(cola.Size(t))
                    System.out.println("El tamano de la cola fue modificado exitosamente");
                else
                    System.out.println("No ha sido posible modificar la cola");
                break; 
            case 2:
                System.out.print("Ingrese el valor a agregar: ");
                int valor = sc.nextInt();
                
                if(cola.Insert(valor))
                    System.out.println("Se agrego el valor exitosamente");
                else
                    System.out.println("No fue posible agregar el valor");
                break;
            case 3:
                int e = cola.Extract();
                
                if (e == -1)
                    System.out.println("La cola esta vacia");
                else
                    System.out.println("Se elimino el nodo con valor de: " +e);
                break;
            case 4:
                cola.Print();
                break;
            case 5:
                System.out.println("Saliendo..");
                break;
            default:
                System.out.println("Opcion no valida. Por favor, seleccione una de las opciones del menu.");
        }
    }
}
