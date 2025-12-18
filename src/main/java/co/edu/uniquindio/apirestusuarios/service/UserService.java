package co.edu.uniquindio.apirestusuarios.service;

import co.edu.uniquindio.apirestusuarios.exception.*;
import co.edu.uniquindio.apirestusuarios.model.User;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;


@Service
public class UserService {
    private List<User> users= new ArrayList<User>();
    private long nextId= 1L;

    public User createUser(User user){
        if(emailExists(user.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists: " + user.getEmail());
        }
        user.setId(nextId++);
        users.add(user);
        return user;
    }

    public User findById(Long id){
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException("User with id "+id+" not found"));
    }

    public boolean emailExists(String email){
        for(User user:users){
            if(user.getEmail().equalsIgnoreCase(email)){
                return true;
            }
        }return false;
    }

    public List<User> getAllUsers(){
        return users;
    }


}
