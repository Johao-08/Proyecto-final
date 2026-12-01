/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajofinal;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author johao
 */
public class TrabajoFinal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        //Declaracion de variables
      double metaAho;
        int opcion;
        double gastoAli = 0;
        double gastoTrans = 0;
        double gastoEdu = 0;
        double gastoOtros = 0;
        double valor;
        int tipo;
        int totalMovimientos = 0;
        double totalIngresos = 0;
        double totalGastos = 0;
        double balance = 0;
        double porcentajeGastos;
        double ahorroDisponible;
        double diferenciaMeta;
        double parcial;
        

        System.out.printf("-----------------------------------------------------------"
                + "\nSistema de planificación y seguimiento del ahorro personal\n"
                + "-----------------------------------------------------------\n\n");

        System.out.print("Ingrese su meta de ahorro mensual: ");
        metaAho = entrada.nextDouble();

        while (metaAho <= 0) {
            System.out.printf("El valor ingresado no puede ser menor o igual a 0\n"
                    + "Vuelva a ingresar la meta de ahorro: ");
            metaAho = entrada.nextDouble();
        }

        // Opciones de acciones
        System.out.printf("\nOpciones de registro\n1. Ingreso\n2. Gasto\n0. Finalizar\n"
                + "Ingrese la acción que quiere hacer: ");
        opcion = entrada.nextInt();

        while (opcion < 0 || opcion > 2) {
            System.out.printf("\nOpción inválida\nElija una de las opciones:"
                    + "\n1. Ingreso\n2. Gasto\n0. Finalizar\n"
                    + "Ingrese la acción que quiere hacer: ");
            opcion = entrada.nextInt();
        }

        // Corrección: el ciclo se repite mientras la opción sea distinta de 0
        while (opcion != 0) {
            switch (opcion) {
                case 1:
                    // Ingreso
                    System.out.print("Ingrese el ingreso obtenido: ");
                    valor = entrada.nextDouble();

                    while (valor <= 0) {
                        System.out.printf("El valor debe ser mayor a 0\nIngrese "
                                + "nuevamente el ingreso: ");
                        valor = entrada.nextDouble();
                    }

                    totalIngresos = totalIngresos + valor;
                    totalMovimientos = totalMovimientos + 1;
                    balance = totalIngresos - totalGastos;

                    System.out.printf("Ingreso registrado: $%.2f\nBalance "
                            + "acumulado actual: $%.2f\n", valor, balance);
                    break;

                case 2:
                    // Gasto
                    System.out.print("Ingrese el gasto realizado: ");
                    valor = entrada.nextDouble();

                    while (valor <= 0) {
                        System.out.printf("El valor debe ser mayor a 0\nIngrese "
                                + "nuevamente el gasto: ");
                        valor = entrada.nextDouble();
                    }

                    System.out.printf("Tipo de gastos:\n"
                            + "1. Alimentos\n2. Transporte\n3. Educación\n4. Otros "
                            + "gastos\nSeleccione la categoría del gasto: ");
                    tipo = entrada.nextInt();

                    while (tipo < 1 || tipo > 4) {
                        System.out.printf("Tipo no válido. Seleccione una categoría (1-4): ");
                        tipo = entrada.nextInt();
                    }

                    switch (tipo) {
                        case 1:
                            gastoAli = gastoAli + valor;
                            break;
                        case 2:
                            gastoTrans = gastoTrans + valor;
                            break;
                        case 3:
                            gastoEdu = gastoEdu + valor;
                            break;
                        case 4:
                            gastoOtros = gastoOtros + valor;
                            break;
                    }

                    totalGastos = totalGastos + valor;
                    totalMovimientos = totalMovimientos + 1;
                    balance = totalIngresos - totalGastos;

                    System.out.printf("Gasto registrado: $%.2f\n"
                            + "Balance actual: $%.2f\n", valor, balance);
                    break; // Corrección: cierre explícito del case 2
            }

            // Solicitar la siguiente acción para evaluar si continúa el while
            System.out.printf("\nOpciones de registro\n1. Ingreso\n2. Gasto\n0. Finalizar\n"
                    + "Ingrese la acción que quiere hacer: ");
            opcion = entrada.nextInt();

            while (opcion < 0 || opcion > 2) {
                System.out.printf("\nOpción inválida\nElija una de las opciones:"
                        + "\n1. Ingreso\n2. Gasto\n0. Finalizar\n"
                        + "Ingrese la acción que quiere hacer: ");
                opcion = entrada.nextInt();
            }
        }

        System.out.println("\nFinalizado el registro de movimientos");
    
    System.out.printf("\n-----------------------------------------------------------\nRESUMEN ECONÓMICO MENSUAL\n-----------------------------------------------------------\n");
    
    if (totalMovimientos == 0){
    
        System.out.println("No se registraron movimientos");
    }
    
    System.out.printf("Total de movimiento registro: %d\n"
            + "Total de ingreso: %.2f\n"
            + "Total de gastos: %.2f\n"
            + " -Alimentacion: %.2f\n"
            + " -Transporte: %.2f\n"
            + " -Educacion: %.2f\n"
            + " -Otros gastos: %.2f\n"
            + "Balance final: %.2f\n", totalMovimientos, totalIngresos, totalGastos,
            gastoAli, gastoTrans, gastoEdu, gastoOtros, balance);
    
    if (totalIngresos > 0) {
            porcentajeGastos = (totalGastos / totalIngresos) * 100;
            System.out.printf("Porcentaje de ingresos gastado   : %.2f%%\n", porcentajeGastos);
        } else if (totalGastos > 0) {
            System.out.println("Porcentaje de ingresos gastado   : No calculable (no hubo ingresos registrados).");
        } else {
            System.out.println("Porcentaje de ingresos gastado   : 0.00%");
        }
    
    if (balance > 0) {
            ahorroDisponible = balance;
        } else {
            ahorroDisponible = 0;
        }
    
    diferenciaMeta = ahorroDisponible - metaAho;
    
    System.out.printf("Meta de ahorro establecida: %.2f\n"
            + "Dinero disponible para ahorro: %.2f\n"
            + "Diferencia respecto a la meta: %.2f\n", metaAho, ahorroDisponible,
            diferenciaMeta);
    
    parcial = metaAho - ahorroDisponible;
    
    System.out.print("Valoración de cumplimiento       : ");
        if (totalMovimientos == 0) {
            System.out.println("No cumplida (no se registraron movimientos).");
        } else if (ahorroDisponible > metaAho) {
            System.out.printf("¡Meta superada! Excediste tu meta por $%.2f.\n", diferenciaMeta);
        } else if (ahorroDisponible == metaAho) {
            System.out.println("¡Meta cumplida exactamente!");
        } else if (ahorroDisponible > 0) {
            System.out.printf("Meta parcialmente alcanzada (faltaron $%.2f).\n", parcial );
        } else {
            System.out.println("Meta no alcanzada (balance cero o negativo, sin ahorro disponible).");
        }

        System.out.println("-----------------------------------------------------------");
    
    }

}
