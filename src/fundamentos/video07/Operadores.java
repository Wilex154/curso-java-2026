package fundamentos.video07;

public class Operadores {


    //Aritmeticos
    // +Suma
    // -Resta
    // *Multiplicacion
    // /Division
    // %Modulo

    //Logicos, relacionales, booleanos
    // >mayor que
    // < menor que
    //>= mayor o igual que
    //<= menor o que igual
    //!= distinto de que
    public static void main(String[] args){

        //int edad=15;
        //edad++; incrementa en 1
        //edad--; menora en 1
        //edad+=10;//incrementa el numero segun lo que le digamos

        //double num1=7;//auqnue este con double no importa el sistema le pone asi 7.0
       // double num2=3;
       // System.out.println(num1%num2);

        //double num1=5;//si solo se pone double en el resultado va seguir diviendo y no da el numero exacto
        //int num2=2;//si a uno se le pone el double ya divide como decimales
        //double resultado=(double)num1/num2;
        //System.out.println(resultado);

        int edad = 19;

        String nombre="Juan tiene ";
        System.out.println(nombre + edad+" años");

        int a = 5;
        System.out.println(a++);
        System.out.println(++a);
        System.out.println(17 % 5);
    }

}

