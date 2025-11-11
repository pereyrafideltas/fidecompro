package model;

public abstract class User extends NamedEntity {

    private String username;
    private String password;
    private boolean active = true;

    protected User(String id, String nombre, String username, String password) {
        super(id, nombre);
        this.username = username;
        this.password = password;
    }

    public String getUsername(){
        return username;
    }

    public String getPassword(){
        return password;
    }

    public boolean isActive(){
        return active;
    }

    public void setActive(boolean active){
        this.active = active;
    }

    public abstract String role();
}
