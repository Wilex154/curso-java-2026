package fundamentos.video17;

import java.util.Scanner;

public class UsoSwitch2 {

    public static void main(String[]args){

        Scanner entrada=new Scanner(System.in);

        System.out.println("Introduce dia de la semana");

        String dia_semana=entrada.nextLine();

        String resultado=switch (dia_semana){
        case "Lunes"->"Laborable";
        case "Martes"->"Laborable";
        case "Miercoles"->"Laborable";
        case "Jueves"->"Laborable";
        case "Viernes"->"Laborable";
            case "Sabado"->"Descanso";
            case "Domingo"->"Descanso";
        //default->"No valido";
            default -> {
                System.out.println("Porcesando..");
                yield "Dia no valido";
            }

        };
        System.out.println(resultado);
    }
}
