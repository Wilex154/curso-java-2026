package fundamentos.video21;

import javax.swing.*;

public class UsoFor {

    public static void main(String[] args){
        /*
        for(int i=55;i>45;i--) {

            System.out.println("Wilmer");

        }

         */

        String mail= JOptionPane.showInputDialog("Introduce tu correo");
        boolean arroba=false;

        for(int i=0;i<mail.length();i++){

            if(mail.charAt(i)=='@')arroba=true;

        }

        if(arroba=true)System.out.println("Mail correcto");

        else System.out.println("Mail incorrecto");


    }
}
