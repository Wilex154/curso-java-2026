package fundamentos.video16;
import java.util.*;

public class Condicionales {
    public static void main( String[] args){

        Scanner entrada=new Scanner(System.in);

        System.out.println("Introduce tu edad, por favor");

        int edad=entrada.nextInt();

        if(edad<=18) System.out.println("Eres muy joven");

        else if(edad<=35) System.out.println("Res joven");

        else if(edad<=60) System.out.println("Estas grande");

        else if(edad<=90) System.out.println("Cuidate");

        else System.out.println("Donde vas con eso");

        //else {
           // System.out.println("Eres menos de edad)");
        //}


    }
}
