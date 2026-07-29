import javax.swing.*;

public class ejemplo_5 {
    static void main(String[] args) {

        int opcion;

        do {

            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "MENÚ\n\n"
                                    + "1. Saludar\n"
                                    + "2. Salir"
                    )
            );

            if (opcion == 1) {

                JOptionPane.showMessageDialog(
                        null,
                        "¡Hola, bienvenido!"
                );

            }

        } while (opcion != 2);

        JOptionPane.showMessageDialog(
                null,
                "Programa finalizado"
        );

    }
}
