import javax.swing.*;

public class ejemplo_3 {
    static void main(String[] args) {

        String clave;

        do {

            clave = JOptionPane.showInputDialog(
                    "Ingrese la contraseña"
            );

        } while (!clave.equals("1234"));

        JOptionPane.showMessageDialog(
                null,
                "Acceso permitido"
        );


    }
}
