/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.io.Serializable;

/**
 *
 * @author dam2_alu10@inf.ald
 */
public interface Hello extends Remote {//HELLO

    /*
        Método invocado de forma remota para saber cuando un usuario envia un mensaje
    */
    public void recibirMensajes(String userDe, String message) throws RemoteException;
}

