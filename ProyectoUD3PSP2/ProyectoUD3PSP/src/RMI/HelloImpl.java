/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RMI;

import RMI.Hello;
import controller.register.RegisterController;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author dam2_alu10@inf.ald
 */
public class HelloImpl extends UnicastRemoteObject implements Hello {//HELLOIMPL
    /*
        Referencia al controlador para poder saber que datos se reciben
    */
    public RegisterController controller;
    
    public HelloImpl(RegisterController controller) throws RemoteException {
        super();
        this.controller = controller;
    }
     /*
        Cuando llega el mensaje se notifica
    */

    @Override
    public void recibirMensajes(String userDe, String message) throws RemoteException {
        controller.mensajeRecibido(userDe, message);
    }

}
