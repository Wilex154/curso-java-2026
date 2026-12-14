package fundamentos.video09;


public class ConversionTipos {

    public static void main(String[] args) {

        int numero1=100;
        int numero2=100;

        //byte resultado=numero1+numero2; esto si da error
       // byte resultado=(byte)(numero1+numero2);//convierte a byte y no da erro
        int resultado = numero1 + numero2;
        System.out.println(resultado);

       // System.out.println(((Object)numero2).getClass().getSimpleName());

    }

}
