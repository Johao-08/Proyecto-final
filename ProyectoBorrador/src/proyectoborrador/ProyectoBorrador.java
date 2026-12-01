/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoborrador;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author johao
 */
public class ProyectoBorrador {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        double metaAho;
        int opcion;
        double gastoAli = 0;
        double gastoTrans = 0;
        double gastoEdu = 0;
        double gastoOtros = 0;
        double valor;
        int tipo;
        double totalIngresos = 0;
        double totalGastos = 0;
        double balance = 0;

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
    }
    //Comenzar a preguntar opciones de Gasto o Ingreso 
    
    //Si es gasto mostrasar una pantalla para seleccionar entre tipos 
    
    //Si es que es gasto o ingreso hacer un balamce para evaluar el dinero que dispone
    
}
