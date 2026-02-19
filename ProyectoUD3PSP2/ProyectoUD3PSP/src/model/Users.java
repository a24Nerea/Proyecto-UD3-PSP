/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author dam2_alu10@inf.ald
 */
public class Users {

    private ArrayList<User> listUsers;

    public Users() {
        this.listUsers = new ArrayList<>();
    }

    public Users(ArrayList<User> listUsers) {
        this.listUsers = listUsers;
    }

    public void addListUsers(User user) {
        String name = user.getName();
        if (name != null) {
            listUsers.add(user);
        }
    }

    public ArrayList<User> getListUsers() {
        return listUsers;
    }

    public void setListUsers(ArrayList<User> listUsers) {
        this.listUsers = listUsers;
    }

}
