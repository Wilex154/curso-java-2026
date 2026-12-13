package fundamentos.video09;


public class ConversionTipos {

    public static void main(String[] args) {

        byte numero1=15;
        byte numero2=25;

        //byte resultado=numero1+numero2; esto si da error
        byte resultado=(byte)(numero1+numero2);//convierte a byte y no da erro

        System.out.println(((Object)numero2).getClass().getSimpleName());

    }

}
