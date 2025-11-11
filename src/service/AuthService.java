package service;

import model.User;
import repo.UsuariosRepo;

public class AuthService {

    private final UsuariosRepo repo = new UsuariosRepo();

    public User login(String u, String p){
        User x = repo.byUsername(u);
        if(x != null && x.isActive() && x.getPassword().equals(p)){
            return x;
        }
        return null;
    }
}
