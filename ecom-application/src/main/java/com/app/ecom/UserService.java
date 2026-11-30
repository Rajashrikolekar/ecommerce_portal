package com.app.ecom;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class UserService {
    List<User>userList=new ArrayList<>();
    public List<User> fetchAllUsers(){
        return  userList;
    }

    public void addUser(User user) {
        userList.add(user);
    }

    public User fetchUser(Long id) {
        return userList.stream().filter(user->user.getId().equals(id)).findFirst().get();
    }

    public boolean updateUser(User updatedUser, Long id) {
       return userList.stream().filter(u->u.getId().equals(id))
               .findFirst()
               .map(existingUser->{
                       existingUser.setFirstName(updatedUser.getFirstName());
                       existingUser.setLastName(updatedUser.getLastName());
                       return true;
               }).orElse(false);
    }
}
