package com.piyush.Ecomm.servive;

import com.piyush.Ecomm.model.User;
import com.piyush.Ecomm.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private Userrepo userrepo;
    public User registeruser( User user) {
        try {
            User newUser = userrepo.save(user);
            System.out.println("user is add succesfully");
            return  newUser;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public User loginuser(String email, String password) {
        User user = userrepo.findByEmail(email);
        if (user!=null && user.getPassword().equals(password)){
            return user;
        }
         return null; //invaid credential
    }

    public List<User> getAllUser() {
        return userrepo.findAll();
    }
}
