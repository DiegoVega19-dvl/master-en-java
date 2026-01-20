/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package variables;

import javax.swing.JOptionPane;

/**
 *
 * @author diego
 */
public class SistemaNumerico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        String numeroStr = JOptionPane.showInputDialog(null, "ingrese un numero entero");

        int numeroDecimal = 0;
        try {

            numeroDecimal = Integer.parseInt(numeroStr);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(null, "ingrese solo numeros enteros");
            main(args);
            System.exit(0);

        }

        System.out.println("el numero: " + numeroDecimal + " a binario es: " + Integer.toBinaryString(numeroDecimal));

        int numeroBinario = 0b11001000;
        System.out.println("el numero 11001000 a decimal es: " + numeroBinario);

        System.out.println("el numero octal de 200 es igual a: " + Integer.toOctalString(numeroDecimal));

        System.out.println("el numero hexadecimal de 200 es: " + Integer.toHexString(numeroDecimal));

        // los numeros octales en java se presentan poniendo un 0 al pincipio
        int numeroOctal = 0123;
        System.out.println("el numero 123 a octal es: " + numeroOctal);

        // los numeros hexadecimales se representan poniendo un 0x al principio
        int numeroHexadecimal = 0x1f4;

        System.out.println("el numero hexadecimal: 1f4 , a decimal es: " + numeroHexadecimal);

        String mensaje = "el numero: " + numeroDecimal + " a binario es: " + Integer.toBinaryString(numeroDecimal);

        mensaje += "\n el numero octal de 200 es igual a: " + Integer.toOctalString(numeroDecimal);

        JOptionPane.showMessageDialog(null, mensaje);
    }

}
