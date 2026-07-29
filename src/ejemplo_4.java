import javax.swing.*;

public class ejemplo_4 {
    static void main(String[] args) {

        int numero;
        int contador = 1;

        numero = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Ingrese un número"
                )
        );

        do {

            JOptionPane.showMessageDialog(
                    null,
                    numero + " x " + contador + " = " + (numero * contador)
            );

            contador++;

        } while (contador <= 10);

    }
}
