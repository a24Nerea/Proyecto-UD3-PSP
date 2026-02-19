/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nerea
 */
public class Messages {
    
    public String userEnvia;
    public String messageTexto;
    public String userRecibe;

    public Messages(String userEnvia, String messageTexto, String userRecibe) {
        this.userEnvia = userEnvia;
        this.messageTexto = messageTexto;
        this.userRecibe = userRecibe;
    }

    public String getUserEnvia() {
        return userEnvia;
    }

    public void setUserEnvia(String userEnvia) {
        this.userEnvia = userEnvia;
    }

    public String getMessageTexto() {
        return messageTexto;
    }

    public void setMessageTexto(String messageTexto) {
        this.messageTexto = messageTexto;
    }

    public String getUserRecibe() {
        return userRecibe;
    }

    public void setUserRecibe(String userRecibe) {
        this.userRecibe = userRecibe;
    }
}
