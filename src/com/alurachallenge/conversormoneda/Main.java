package com.alurachallenge.conversormoneda;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        ConsultaTasaDeCambio consulta = new ConsultaTasaDeCambio();

        while (opcion != 7) {
            System.out.println("===========================================");
            System.out.println("     Sea bienvenido/a al Conversor de Moneda =) ");
            System.out.println("===========================================");
            System.out.println("1) Dólar estadounidense (USD) ==> Peso Chileno (CLP)");
            System.out.println("2) Peso Chileno (CLP) ==> Dólar estadounidense (USD)");
            System.out.println("3) Euro (EUR) ==> Peso Chileno (CLP)");
            System.out.println("4) Peso Chileno (CLP) ==> Euro (EUR)");
            System.out.println("5) Dólar estadounidense (USD) ==> Peso Argentino (ARS)");
            System.out.println("6) Peso Argentino (ARS) ==> Dólar estadounidense (USD)");
            System.out.println("7) Salir");
            System.out.println("*************************************************");
            System.out.print("Elija una opción válida: ");

            try {
                opcion = teclado.nextInt();
                teclado.nextLine();

                double cantidad;
                double tasa;
                double resultado;

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese la cantidad en USD a convertir: ");
                        cantidad = teclado.nextDouble();
                        teclado.nextLine();
                        tasa = consulta.obtenerTasa("USD", "CLP");
                        if (tasa > 0) {
                            resultado = cantidad * tasa;
                            System.out.printf("%.2f USD equivale a %.2f CLP\n", cantidad, resultado);
                        }
                        break;
                    case 2:
                        System.out.print("Ingrese la cantidad en CLP a convertir: ");
                        cantidad = teclado.nextDouble();
                        teclado.nextLine();
                        tasa = consulta.obtenerTasa("USD", "CLP");
                        if (tasa > 0) {
                            resultado = cantidad / tasa;
                            System.out.printf("%.2f CLP equivale a %.2f USD\n", cantidad, resultado);
                        }
                        break;
                    case 3:
                        System.out.print("Ingrese la cantidad en EUR a convertir: ");
                        cantidad = teclado.nextDouble();
                        teclado.nextLine();
                        tasa = consulta.obtenerTasa("EUR", "CLP");
                        if (tasa > 0) {
                            resultado = cantidad * tasa;
                            System.out.printf("%.2f EUR equivale a %.2f CLP\n", cantidad, resultado);
                        }
                        break;
                    case 4:
                        System.out.print("Ingrese la cantidad en CLP a convertir: ");
                        cantidad = teclado.nextDouble();
                        teclado.nextLine();
                        tasa = consulta.obtenerTasa("EUR", "CLP");
                        if (tasa > 0) {
                            resultado = cantidad / tasa;
                            System.out.printf("%.2f CLP equivale a %.2f EUR\n", cantidad, resultado);
                        }
                        break;
                    case 5:
                        System.out.print("Ingrese la cantidad en USD a convertir: ");
                        cantidad = teclado.nextDouble();
                        teclado.nextLine();
                        tasa = consulta.obtenerTasa("USD", "ARS");
                        if (tasa > 0) {
                            resultado = cantidad * tasa;
                            System.out.printf("%.2f USD equivale a %.2f ARS\n", cantidad, resultado);
                        }
                        break;
                    case 6:
                        System.out.print("Ingrese la cantidad en ARS a convertir: ");
                        cantidad = teclado.nextDouble();
                        teclado.nextLine();
                        tasa = consulta.obtenerTasa("USD", "ARS");
                        if (tasa > 0) {
                            resultado = cantidad / tasa;
                            System.out.printf("%.2f ARS equivale a %.2f USD\n", cantidad, resultado);
                        }
                        break;
                    case 7:
                        System.out.println("Saliendo del conversor. ¡Gracias por usarlo!");
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, intente de nuevo.");
                }

            } catch (Exception e) {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                teclado.nextLine();
                opcion = 0;
            }
        }
        teclado.close();
    }
}
