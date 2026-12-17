package fundamentos.video19;

import java.util.Scanner;

public class UsoWhile2 {
    public static void main (String[]args){

        //System.out.print(Math.random());
        int aleatorio=(int)(Math.random()*100);

        Scanner entrada=new Scanner(System.in);

        //System.out.println(aleatorio);

        int intento=0;
        int numerosUsuario=0;

        //while(aleatorio!=numerosUsuario){
        do {
            intento++;
            System.out.println("Introduce un numero entre 0 y 99");
            numerosUsuario=entrada.nextInt();

            if(aleatorio>numerosUsuario) System.out.println("Mas alto");

            else if(aleatorio<numerosUsuario) System.out.println("Mas bajo");
        }while(aleatorio!=numerosUsuario);
        System.out.println("Correcto lo has adivinado en "+ intento + "intentos");

    }
}
