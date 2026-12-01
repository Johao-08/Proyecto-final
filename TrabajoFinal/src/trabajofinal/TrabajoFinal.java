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
        //Ingresar la meta de ahorro; no mayor a 0 o numeros negativos
        System.out.print("Ingrese su meta de ahorro mensual: ");
        metaAho = entrada.nextDouble();

        //Condicional while para que el ahorro no se pueda poner con numeros negativos
        while (metaAho <= 0) {
            System.out.printf("El valor ingresado no puede ser menor o igual a 0\n"
                    + "Vuelva a ingresar la meta de ahorro: ");
            metaAho = entrada.nextDouble();
        }

        // Opciones de acciones para registrar si hiciste un ahorro, gasto o quieres terminar
        System.out.printf("\nOpciones de registro\n1. Ingreso\n2. Gasto\n0. Finalizar\n"
                + "Ingrese la acción que quiere hacer: ");
        opcion = entrada.nextInt();

        // Condicional para que las opciones no salgan del rango 0 a 2
        while (opcion < 0 || opcion > 2) {
            System.out.printf("\nOpción inválida\nElija una de las opciones:"
                    + "\n1. Ingreso\n2. Gasto\n0. Finalizar\n"
                    + "Ingrese la acción que quiere hacer: ");
            opcion = entrada.nextInt();
        }

        // El ciclo se repite mientras la opción sea distinta de 0
        while (opcion != 0) {
            
            //Switch para ingresar si la opcion es un ingreso o gasto
            switch (opcion) {
                case 1:
                    // Ingreso
                    System.out.print("Ingrese el ingreso obtenido: ");
                    valor = entrada.nextDouble();

                    // Condicional while para que el valor sea menor ni igual de 0
                    while (valor <= 0) {
                        System.out.printf("El valor debe ser mayor a 0\nIngrese "
                                + "nuevamente el ingreso: ");
                        valor = entrada.nextDouble();
                    }
                    
                    //valores acumuladores y contadores
                    
                    //Valores positivos que tenemos en nuestro ahorro
                    totalIngresos = totalIngresos + valor; //acumuladora
                    
                    // Contador de acciones realizadas
                    totalMovimientos = totalMovimientos + 1;//contador
                    
                    //Creacion de un valor para balance 
                    balance = totalIngresos - totalGastos;//acumulador

                    System.out.printf("Ingreso registrado: $%.2f\nBalance "
                            + "acumulado actual: $%.2f\n", valor, balance);
                    break;

                case 2:
                    // Gasto
                    System.out.print("Ingrese el gasto realizado: ");
                    valor = entrada.nextDouble();
                    
                    //Condicional while para que el valor sea menor ni igual de 0
                    while (valor <= 0) {
                        System.out.printf("El valor debe ser mayor a 0\nIngrese "
                                + "nuevamente el gasto: ");
                        valor = entrada.nextDouble();
                    }

                    //Seleccion de tipo de gasto 
                    System.out.printf("Tipo de gastos:\n"
                            + "1. Alimentos\n2. Transporte\n3. Educación\n4. Otros "
                            + "gastos\nSeleccione la categoría del gasto: ");
                    tipo = entrada.nextInt();
                    
                    //While para que los valores no salgan del intervalo de 1-4
                    while (tipo < 1 || tipo > 4) {
                        System.out.printf("Tipo no válido\nSeleccione una categoría (1-4): ");
                        tipo = entrada.nextInt();
                    }

                    //Switch para seleccionar un tipo de gasto
                    switch (tipo) {
                        case 1:
                            
                            //Acumulador para guardar y sumar valores a Gasto de alimentacion
                            gastoAli = gastoAli + valor;
                            break;
                        case 2:
                            
                            //Acumulador para guardar y sumar valores a Gasto de transporte
                            gastoTrans = gastoTrans + valor;
                            break;
                        case 3:
                            
                            //Acumulador para guardar y sumar valores a Gasto de Educacion
                            gastoEdu = gastoEdu + valor;
                            break;
                        case 4:
                            
                            //Acumulador para guardar y sumar valores a otros gastos
                            gastoOtros = gastoOtros + valor;
                            break;
                    }

                    //Variables de contador y acumuladores
                    
                    //Variable para guardar un total de gastos que el usuario hizo
                    totalGastos = totalGastos + valor;//Acumulador
                    
                    //Variable para guardar los movimientos que se hizo en el programa
                    totalMovimientos = totalMovimientos + 1;//Contador
                    
                    //Variable balance para saber si nuestra meta de ahorro esta en positivos o negativos
                    balance = totalIngresos - totalGastos;//Acumulador

                    System.out.printf("Gasto registrado: $%.2f\n"
                            + "Balance actual: $%.2f\n", valor, balance);
                    break; 
            }

            // Solicita la siguiente acción para evaluar si continúa el while
            System.out.printf("\nOpciones de registro\n1. Ingreso\n2. Gasto\n0. "
                    + "Finalizar\n"
                    + "Ingrese la acción que quiere hacer: ");
            opcion = entrada.nextInt();

            //ciclo while para decidir si salir o no
            while (opcion < 0 || opcion > 2) {
                System.out.printf("\nOpción inválida\nElija una de las opciones:"
                        + "\n1. Ingreso\n2. Gasto\n0. Finalizar\n"
                        + "Ingrese la acción que quiere hacer: ");
                opcion = entrada.nextInt();
            }
        }

        System.out.println("\nFinalizado el registro de movimientos");
    
    System.out.printf("\n------------------------------------------------------"
            + "-----\nRESUMEN ECONÓMICO MENSUAL\n------------------------------"
            + "-----------------------------\n");
    
    //Condicion si es que no se hacen movimientos dentro de la aplicacion
    if (totalMovimientos == 0){
    
        System.out.println("No se registraron movimientos");
    }
    
    
    //Declaracion de los ingresos y gastos;tipo de gastos que hace el ussuario
    System.out.printf("Total de movimiento registro: %d\n"
            + "Total de ingreso: %.2f\n"
            + "Total de gastos: %.2f\n"
            + " -Alimentacion: %.2f\n"
            + " -Transporte: %.2f\n"
            + " -Educacion: %.2f\n"
            + " -Otros gastos: %.2f\n"
            + "Balance final: %.2f\n", totalMovimientos, totalIngresos, totalGastos,
            gastoAli, gastoTrans, gastoEdu, gastoOtros, balance);
    
    
    //Condicional si para calcular si es que se puede sacar el porcentaje de gasto
    if (totalIngresos > 0) {
        
            //Calculo para sacar el porcentaje de gasto que se tiene 
            porcentajeGastos = (totalGastos / totalIngresos) * 100;
            System.out.printf("Porcentaje de ingresos gastado   : %.2f%%\n", porcentajeGastos);
        } else if (totalGastos > 0) {
            
            //Condicion en caso que el gasto sea mayor de 0 y el valor de total de ingreso sea 0 o menos
            System.out.println("Porcentaje de ingresos gastado   : No calculable");
        } else {
            
            // en el caso que los dos sean 0 el porcentaje queda como 0
            System.out.println("Porcentaje de ingresos gastado   : 0%");
        }
    
    if (balance > 0) {
        
            //ejecucion en caso de que el balance sea positivo
            ahorroDisponible = balance;
        } else {
        
            //ejecucion en caso de que el balance sea negativo o 0
            ahorroDisponible = 0;
        }
    
    //calculo de diferencia de meta
    diferenciaMeta = ahorroDisponible - metaAho;
    
    //impresion de los valores
    System.out.printf("Meta de ahorro establecida: %.2f\n"
            + "Dinero disponible para ahorro: %.2f\n"
            + "Diferencia respecto a la meta: %.2f\n", metaAho, ahorroDisponible,
            diferenciaMeta);
    
    //parcial en caso de que la meta no fue alcanzada por poco
    parcial = metaAho - ahorroDisponible;
    
    System.out.println("Valoración de cumplimiento       : ");
    
        //If para ver las condiciones de cuantos movimientos se realizaron
        
        if (totalMovimientos == 0) {
            
            //cuando no se hicieron movimientos
            System.out.println("No cumplida (no se registraron movimientos)");
        } else if (ahorroDisponible > metaAho) {
            
            //cuandp el ahorro supera a la meta ingresada
            System.out.printf("¡Meta superada! Excediste tu meta por $%.2f.\n", 
                    diferenciaMeta);
        } else if (ahorroDisponible == metaAho) {
            
            //Cuando la meta se completa por lo mismo que se ingreso
            System.out.println("¡Meta cumplida exactamente!");
        } else if (ahorroDisponible > 0) {
            
            //Cuando falto poco para alcanzar la meta
            System.out.printf("Meta parcialmente alcanzada(faltaron $%.2f)\n", 
                    parcial );
        } else {
            
            //caudno no se alcanzo porque no hay ahorros
            System.out.println("Meta no alcanzada (sin ahorro disponible)");
        }

        System.out.println("---------------------------------------------------"
                + "--------");
    
    }

}
