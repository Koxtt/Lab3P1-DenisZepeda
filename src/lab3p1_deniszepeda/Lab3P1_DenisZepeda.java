/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab3p1_deniszepeda;

import java.util.Scanner;

/**
 *
 * @author MARY
 */
public class Lab3P1_DenisZepeda {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entry = new Scanner(System.in);
        int opc = 0;
        int a = 0;
        int b = 0;
        int result = 0;


        do {
            System.out.println("Menu de tres opciones");
            System.out.println("1) Potencia");
            System.out.println("2) Aproximacion a PI");
            System.out.println("3) Time Clock");
            System.out.println("0) Salir ");

            opc = entry.nextInt();

            switch (opc) {
                case 1:
                    System.out.println("Ingrese la base del numero: ");
                    a = entry.nextInt();
                    System.out.println("Ingrese el exponente del numero: ");
                    b = entry.nextInt();
                    result = 1 * a;
                    if (b == 0) {
                        b = 1;
                        System.out.println(result);
                        break;
                    }else
                        for (int i = 1; i < b; i++) {
                        result = result*a;
                        }
                            System.out.println(result);
 
                    break;
                case 2:
                    double n=0;
                    System.out.println("Limite");
                    double limite=entry.nextInt();
                    
                    double base=-1;
                    double suma =0;
                    double sum = 0;
                    double resulta = 0;
                    double sumatoria = 0;
                    
                    for (int i = 0; i < limite; i++) {
                        sum = Math.pow(base, n);
                        suma=((2 * n) + 1);
                        sumatoria = sum / suma;
                        resulta += sumatoria;
                        n++;    
                    }
                    double resultado=resulta * 4;
                    System.out.println("La sumatoria de los numeros es de: " + resultado);
                    break;
                case 3:
                    System.out.println("Ingrese un limite impar al codigo ");
                    int lim = 1;
                    lim=entry.nextInt();                 
                    
                    for (int i = 1; i <= lim; i++) {
                        System.out.println(" "); 

                        for (int j = 1; j <= lim - i; j++) {
                            System.out.print(" ");
                        }
 
                        for (int k = 1; k <= i; k++) {
                            System.out.print("* ");
                        }
                        System.out.println();
                    
                    for (int j = 1; j <= lim - i; j++) {
                        System.out.print(" ");
                    }
                    System.out.println();
                    for (int x = 1; x <= lim; x++) {
                        System.out.println(" ");
                    }
                    }
                    
                    break;
                case 0:
                    System.out.println("Usted esta terminando de ejecutar el codigo ");
                    break;

                default:
                    System.out.println("Opcion no valida : ");
                    break;
            }

        } while (opc != 0);

    }

}