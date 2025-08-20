/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grupo3_sistema_gimnasio;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Grupo3_Sistema_Gimnasio {

    public static void main(String[] args) {

        // Creamos una interfaz de usuario que evita las ventanas de JOptionPane
        int opcion1 = JOptionPane.showConfirmDialog(null, "¿Desea ingresar al menú gráfico?");

        if (opcion1 == JOptionPane.YES_OPTION) {
            SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
            return; // Esto evita que continúe el resto del código
        }
        
        // Llamamos al menu basado en la consola
        Menu menu = new Menu();
        menu.mostrarMenu();
    }
}