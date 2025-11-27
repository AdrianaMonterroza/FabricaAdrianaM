package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {

        //Programar una función que permita calcular
        //el salario basico de un analista de datos de sura
        //en contrato de practicas

        //1. calcular las cesantias
        //2. calcular los intereses de las cesantias
        //3. calcular la prima de servicios
        //4. calcular las vacaciones

        //1. calcular las cesantias
        Scanner leer= new Scanner(System.in);

        System.out.print("Digita el nombre completo del empleado😒: ");
        String nombre= leer.nextLine();

        System.out.print("Digite el numero de docuemento del empleado😎: ");
        String documento= leer.nextLine();

        System.out.print("Digite el correo electronico del empleado:🤷‍♀️ ");
        String correo= leer.nextLine();

        System.out.print("Digite la direccion del empleado:📥 ");
        String direccion = leer.nextLine();

        System.out.print("Digite el numero de la cuenta del empleado: 😶‍🌫️ ");
        String cuenta = leer.nextLine();

        System.out.print("Digite el valor hora extra:😎 ");
        Double valorHoraExtra= leer.nextDouble();

        System.out.print("Calcular el valor del salario mensual:🥶 ");
        Double salarioMensual = leer.nextDouble();

        System.out.print("Cantidad horas extras:😒 ");
        Integer numeroHorasExtras = leer.nextInt();

        //llamando o suscribiendo contratos con las funciones

        //llamando a calcular cesantias
        Double cesantias=calcular_Cesantias(salarioMensual, 360);

        //llamando a calcular intereses de las cesantias
        Double interesesCesantias=calcular_intereses_cesantias(salarioMensual);

        //llamando a calcular prima de servicios
        Double primaServicios=calcular_prima_servicios(salarioMensual,360);

        //llamando a calcular vacaciones
        Double vacaciones=calcular_vacaciones(salarioMensual);

        //Salidas
        System.out.println("Cesantias: $"+cesantias);
        System.out.println("Intereses de cesantias: $"+interesesCesantias);
        System.out.println("Prima de serviciso: $"+primaServicios);
        System.out.println("vacaiones: $"+vacaciones);

        Double totalLiquidacion=cesantias+interesesCesantias+primaServicios+vacaciones;
        System.out.println("\nTotal: "+ cesantias+interesesCesantias+primaServicios+vacaciones);
    }

    //Fabrica de funciones
    public static Double calcular_Cesantias(Double salarioMensual, Integer diasTrabajados){
        Double cesantias = salarioMensual*(diasTrabajados/360);
        return cesantias;
    }

    public static Double calcular_intereses_cesantias(Double salarioMensual){
        Double intereses=salarioMensual*0.12;
        return  intereses;

    }
    public static Double calcular_prima_servicios(Double salarioMensual, Integer diasTrabajados){
        Double prima=salarioMensual*(diasTrabajados/360);
        return prima;

    }
    public static Double calcular_vacaciones(Double salarioMensual){
        Double vacaciones=salarioMensual*0.5;
        return vacaciones;
    }
}
