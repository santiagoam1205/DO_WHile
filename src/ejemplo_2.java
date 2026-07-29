import javax.swing.*;

public class ejemplo_2 {
    static void main(String[] args) {

        int numero;
        int suma = 0;

        do {

            numero = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Ingrese un número (0 para terminar)"
                    )
            );

            suma += numero;

        } while (numero != 0);

        JOptionPane.showMessageDialog(
                null,
                "La suma es: " + suma
        );

    }
}
