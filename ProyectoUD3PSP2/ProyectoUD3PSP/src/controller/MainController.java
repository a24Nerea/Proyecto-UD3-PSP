/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import controller.register.RegisterController;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import javax.swing.JOptionPane;
import model.MessageRegister;
import model.User;
import model.Users;
import view.MainJFrame;
import view.register.RegisterJDialog;

/**
 *
 * @author dam2_alu10@inf.ald
 */
public class MainController {

    public MainJFrame view;
    public Users model;
    public static HashMap<String, MessageRegister> historiales = new HashMap<>();

    public MainController(MainJFrame view, Users model) {
        this.view = view;
        this.model = model;
        this.view = view;
        this.view.addRegisterJButtonActionListener(this.getRegisterJButonActionListener());
    }

    public ActionListener getRegisterJButonActionListener() {
        ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                String nameUser = view.getNameJTextField();
                if (nameUser == null || nameUser.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(view, "El nombre no puede estar vacio", "ERROR", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                boolean usuarioExiste = false;
                for (User user : model.getListUsers()) {
                    if (user.getName().equals(nameUser)) {
                        usuarioExiste = true;
                        break;
                    }
                }
                if (!usuarioExiste) {
                    User user = new User(nameUser);
                    model.addListUsers(user);
                } else {
                    int opcion = JOptionPane.showConfirmDialog(view, "El usuario " + nameUser + " ya existe. ¿Quieres ver el historial?", "Usuario existente", JOptionPane.YES_NO_OPTION);
                    if (opcion == JOptionPane.NO_OPTION) {
                        JOptionPane.showMessageDialog(view, "Introduce otro nombre de usuario", "Otro nombre", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                }

                MessageRegister historial = historiales.get(nameUser);
                if (historial == null) {
                    historial = new MessageRegister();
                    historiales.put(nameUser, historial);
                }

                RegisterJDialog rjd = new RegisterJDialog(view, true);
                RegisterController rjc = new RegisterController(rjd, model, nameUser, historial);
                rjd.setVisible(true);

            }
        };
        return al;
    }

}
