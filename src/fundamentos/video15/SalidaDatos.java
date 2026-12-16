package fundamentos.video15;

//import java.util.Scanner;

import javax.swing.*;

public class SalidaDatos {
    public static void main(String[] args) {



            //Scanner entrada = new Scanner(System.in);

            //System.out.println("Introduce tu nombre");


            //String nombre_usuario = entrada.nextLine();

            //System.out.println("Introduce tu edad");

            //int edad = entrada.nextInt();

            //entrada.nextLine();

            //System.out.println("Hola" + nombre_usuario + " Tienes" + edad);

            //entrada.close();
        String nombre_usuario=JOptionPane.showInputDialog("Introduce tu nombre");
        int edad=Integer.parseInt(JOptionPane.showInputDialog("Introduce tu edad"));
        System.out.println("Te llamas " + nombre_usuario +" y el año que viene tendras" + (edad + 1) + "años");

        }


    }

