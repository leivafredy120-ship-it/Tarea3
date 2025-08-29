/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tarea3;

import java.util.Scanner;

/**
 *
 * @author FREDY
 */
public class Tarea3 {

   

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int opcion;
        String continuar;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Calculadora");
            System.out.println("2. Meses del Año");
            System.out.println("3. Descuento de un producto");
            System.out.println("4. Cálculos de Geometría");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch(opcion){
                case 1 -> {
                    do {
                        System.out.print("Ingrese operación (S= Suma, R= Resta, P/M= Producto, D= División): ");
                        char op = sc.next().charAt(0);
                        System.out.print("Ingrese primer número: ");
                        int a = sc.nextInt();
                        System.out.print("Ingrese segundo número: ");
                        int b = sc.nextInt();
                        int resultado = 0;

                        switch(Character.toLowerCase(op)){
                            case 's' -> resultado = a + b;
                            case 'r' -> resultado = a - b;
                            case 'p', 'm' -> resultado = a * b;
 case 'd' ->                {
     if(b != 0)
         System.out.println("Resultado = " + ((double)a / b));
     else
         System.out.println("Error: división entre cero.");
                            }
 default -> System.out.println("Operación inválida.");
                        }

                        if(op=='s'||op=='S'||op=='r'||op=='R'||op=='p'||op=='P'||op=='m'||op=='M')
                            System.out.println("Resultado = " + resultado);

                        System.out.print("¿Desea continuar en calculadora? (si/no): ");
                        continuar = sc.next();
                    } while(continuar.equalsIgnoreCase("si"));
                }

                case 2 -> {
                    do {
                        System.out.print("Ingrese número de mes (1-12): ");
                        int mes = sc.nextInt();
                        System.out.print("Ingrese el año: ");
                        int anio = sc.nextInt();

                        String[] nombresMes = {"enero","febrero","marzo","abril","mayo","junio","julio",
                            "agosto","septiembre","octubre","noviembre","diciembre"};
                        int[] diasMes = {31,28,31,30,31,30,31,31,30,31,30,31};

                        if((anio%4==0 && anio%100!=0) || (anio%400==0)) diasMes[1]=29; // bisiesto

                        if(mes>=1 && mes<=12){
                            System.out.println(nombresMes[mes-1]+" tiene "+diasMes[mes-1]+" días.");
                        }else{
                            System.out.println("Mes inválido.");
                        }

                        System.out.print("¿Desea continuar en meses del año? (si/no): ");
                        continuar = sc.next();
                    } while(continuar.equalsIgnoreCase("si"));
                }

                case 3 -> {
                    do {
                        System.out.print("Ingrese el monto de la compra: Q");
                        double monto = sc.nextDouble();
                        double descuento = 0;

                        if(monto<500) descuento=0;
                        else if(monto<=1000) descuento = monto*0.05;
                        else if(monto<=7000) descuento = monto*0.11;
                        else if(monto<=15000) descuento = monto*0.18;
                        else descuento = monto*0.25;

                        double precioFinal = monto - descuento;
                        System.out.println("Descuento: Q"+descuento);
                        System.out.println("Precio Final: Q"+precioFinal);

                        System.out.print("¿Desea continuar en descuentos? (si/no): ");
                        continuar = sc.next();
                    } while(continuar.equalsIgnoreCase("si"));
                }

                case 4 -> {
                    do {
                        System.out.print("Ingrese figura geométrica (cuadrado/rectangulo/triangulo): ");
                        String figura = sc.next().toLowerCase();

                        switch(figura){
                            case "cuadrado":
                                System.out.print("Ingrese lado: ");
                                double lado = sc.nextDouble();
                                System.out.println("Área = " + (lado*lado));
                                System.out.println("Perímetro = " + (4*lado));
                                break;
                            case "rectangulo":
                                System.out.print("Ingrese base: ");
                                double base = sc.nextDouble();
                                System.out.print("Ingrese altura: ");
                                double altura = sc.nextDouble();
                                System.out.println("Área = " + (base*altura));
                                System.out.println("Perímetro = " + (2*(base+altura)));
                                break;
                            case "triangulo":
                                System.out.print("Ingrese base: ");
                                double b = sc.nextDouble();
                                System.out.print("Ingrese altura: ");
                                double h = sc.nextDouble();
                                System.out.println("Área = " + (b*h/2));
                                break;
                            default:
                                System.out.println("Figura inválida.");
                        }

                        System.out.print("¿Desea continuar en geometría? (si/no): ");
                        continuar = sc.next();
                    } while(continuar.equalsIgnoreCase("si"));
                }

                case 5 -> System.out.println("Saliendo del programa...");

                default -> System.out.println("Opción inválida.");
            }
        } while(opcion!=5);
    }
}


