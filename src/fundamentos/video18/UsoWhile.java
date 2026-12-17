package fundamentos.video18;

import javax.swing.*;

public class UsoWhile {
    public static void main(String[]args){
        String clave="Luenes";
        String pass="";

        while(clave.equals(pass)==false) {

            pass= JOptionPane.showInputDialog("Introduce contraseña");
            if(clave.equals(pass)==false) System.out.println("Contraseña incorrecta");
        }
        System.out.print("Acceso correcto");




    }
}
