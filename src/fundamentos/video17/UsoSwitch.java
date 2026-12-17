package fundamentos.video17;

import java.util.Scanner;

public class UsoSwitch {
    public static void main(String[]args){

        Scanner entrada=new Scanner(System.in);

        System.out.println("Introduce el numero de mes");

        int numero_mes=entrada.nextInt();
        switch (numero_mes){
            case 1:
                System.out.println("Enero");
                break;
            case 2:
                System.out.println("Febrero");
                break;
            case 3:
                System.out.println("Marzo");
                break;
            case 4:
                System.out.println("Abril");
                break;
            default:
                System.out.println("Numero de mes invalido");
        }



    }
}
