/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.register;

import RMI.Hello;
import RMI.HelloImpl;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.NotBoundException;
import java.util.ArrayList;
import model.MessageRegister;
import model.Messages;
import model.User;
import model.Users;
import view.register.RegisterJDialog;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

/**
 *
 * @author dam2_alu10@inf.ald
 */
public class RegisterController {

    public RegisterJDialog view;
    public MessageRegister messageRegister;
    public Users model;
    public String usuarioRegistrado;
    public Hello usuarioDestino;
    public String nombreDestino;//nombreMessageEscribo

    public RegisterController(RegisterJDialog view, Users model, String usuarioRegistrado, MessageRegister historial) {
        this.view = view;
        this.model = model;
        this.messageRegister = historial;
        this.usuarioRegistrado = usuarioRegistrado;
        rmi();
        initComponents();
        this.view.addUserJListActionListener(this.getUserJListActionListener());
        this.view.addSendJButtonActionListener(this.getSendActionListener());
        cargarHistorialEnVista();
    }

    /*
    Listener para cuando se selecciona un usuario en la lista.
     */
    public ListSelectionListener getUserJListActionListener() {
        ListSelectionListener al = new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    String seleccion = view.getUsuarioEscogidoDeLista();
                    if (seleccion != null) {
                        if (seleccion.equals(usuarioRegistrado)) {
                            JOptionPane.showMessageDialog(view, "No puedes enviarte mensajes ni conectarte a ti mismo", "ERROR", JOptionPane.ERROR_MESSAGE);
                            return;
                        } else {
                            System.out.println("Llamando a meConecto con: " + seleccion);
                            meConecto(seleccion);
                        }
                    }
                }
            }
        };
        return al;
    }

    /*
    Carga todos los mensajes del historial en el área de texto de la vista.
     */
    public void cargarHistorialEnVista() {
        for (String otroUsuario : messageRegister.mensages.keySet()) {
            for (Messages msg : messageRegister.getMessage(otroUsuario)) {
                String quien = msg.getUserEnvia();
                String texto = msg.getMessageTexto();
                view.anhadirMessage(quien + ": " + texto);
            }
        }
    }

    /*
    Establecemos la conexion
     */
    public void meConecto(String otroUsuario) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            usuarioDestino = (Hello) registry.lookup("Chat: " + otroUsuario);
            nombreDestino = otroUsuario;
            System.out.println("Conectado a: " + otroUsuario);
            view.setUserConectLabel(usuarioRegistrado + " esta hablando con: " + otroUsuario);
        } catch (RemoteException ex) {
            System.getLogger(RegisterController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (NotBoundException ex) {
            System.getLogger(RegisterController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    /*
    Abrimos puerto para recibir mensajes
     */
    public void rmi() {
        int port = 1099;
        try {
            Registry registry;
            try {
                registry = LocateRegistry.createRegistry(port);
                System.out.println("Registry en puerto: " + port);
            } catch (RemoteException ex) {
                registry = LocateRegistry.getRegistry(port);
                System.out.println("Error al arrancar el servidor RMI: " + ex.getMessage());

            }
            Hello service = new HelloImpl(this);
            String nombre = "Chat: " + usuarioRegistrado;
            registry.rebind(nombre, service);
            System.out.println("Servicio publicado como: " + nombre);

        } catch (RemoteException ex) {
            System.getLogger(RegisterController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            ex.printStackTrace();
        }
    }

    /*
    Procesa los mensajes recibidos por RMI.
     */

    public void mensajeRecibido(String usuarioEscribio, String texto) {
        Messages msg = new Messages(usuarioEscribio, texto, usuarioRegistrado);
        messageRegister.addMessage(usuarioEscribio, msg);
        view.anhadirMessage(usuarioEscribio + ":" + texto);
    }

    public void initComponents() {
        ArrayList<User> listaUsers = model.getListUsers();
        String[] nombresUsers = new String[listaUsers.size()];
        for (int i = 0; i < listaUsers.size(); i++) {
            nombresUsers[i] = listaUsers.get(i).getName();
        }
        view.setUsersJList(nombresUsers);
    }

    public ActionListener getSendActionListener() {
        ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String message = view.getMessageJTextField();
                if (message == null || message.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(view, "El mensaje no puede estar vacio", "ERROR", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String usuarioSeleccionado = view.getUsuarioEscogidoDeLista();
                if (usuarioSeleccionado != null && !message.isEmpty()) {
                    try {
                        if (usuarioDestino != null) {
                            usuarioDestino.recibirMensajes(usuarioRegistrado, message);
                        }
                        Messages ms = new Messages(usuarioRegistrado, message, nombreDestino);
                        messageRegister.addMessage(nombreDestino, ms);
                        view.anhadirMessage(usuarioRegistrado + ": " + message);
                        view.clearTextFieldMessage();
                    } catch (RemoteException ex) {
                        System.getLogger(RegisterController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    }
                }
            }
        };
        return al;
    }
}
