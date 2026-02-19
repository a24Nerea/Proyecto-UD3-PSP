/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author Nerea
 */
public class MessageRegister {

    public HashMap<String, List<Messages>> mensages;

    public MessageRegister() {
        this.mensages = new HashMap<>();
    }

    /*
     Añade un mensaje a la conversación con un usuario.
     */
    public void addMessage(String otroUser, Messages message) {
        if (!mensages.containsKey(otroUser)) {
            mensages.put(otroUser, new ArrayList<>());
        }
        mensages.get(otroUser).add(message);
    }

    /*
     Obtiene la lista de mensajes con un usuario.
     
     */
    public List<Messages> getMessage(String otroUuer) {
        return mensages.getOrDefault(otroUuer, new ArrayList<>());
    }
}
