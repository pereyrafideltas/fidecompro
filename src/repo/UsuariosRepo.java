package repo;

import model.*;

public class UsuariosRepo extends CsvRepository<User> {

    public UsuariosRepo(){
        super("usuarios.csv", "id,nombre,username,password,role,active");
        seed();
    }

    private void seed(){
        if(all().size() == 0){
            add(new Admin("1", "Administrador", "admin", "admin123"));
        }
    }

    @Override
    protected User from(String[] r){
        String role = r.length > 4 ? r[4] : "admin";
        if("seller".equalsIgnoreCase(role)){
            return new Seller(r[0], r[1], r[2], r[3]);
        }else{
            return new Admin(r[0], r[1], r[2], r[3]);
        }
    }

    @Override
    protected String[] to(User u){
        return new String[]{
                u.getId(),
                u.getNombre(),
                u.getUsername(),
                u.getPassword(),
                u.role(),
                String.valueOf(u.isActive())
        };
    }

    public User byUsername(String u){
        return all().stream()
                .filter(x -> x.getUsername().equalsIgnoreCase(u))
                .findFirst()
                .orElse(null);
    }
}
