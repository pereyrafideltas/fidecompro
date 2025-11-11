package model;

public class Seller extends User {

    public Seller(String id, String nombre, String username, String password){
        super(id, nombre, username, password);
    }

    @Override
    public String role(){
        return "seller";
    }
}
