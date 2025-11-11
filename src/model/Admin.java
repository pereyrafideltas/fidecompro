package model;

public class Admin extends User {

    public Admin(String id, String nombre, String username, String password){
        super(id, nombre, username, password);
    }

    @Override
    public String role(){
        return "admin";
    }
}
