/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoud3psp;

import controller.MainController;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import model.Users;
import view.MainJFrame;

/**
 *
 * @author dam2_alu10@inf.ald
 */
public class ProyectoUD3PSP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        MainJFrame mainView = new MainJFrame();
        Users model = new Users();
        MainController mainController = new MainController(mainView, model);
        mainView.setVisible(true);
     
    }
}
