package com.bunty.ecom;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private List<User> userList = new ArrayList<User>();
    private Long userId = 1L;

    public List<User> fetchAllUsers() {
        return userList;
    }

    public Optional<User> fetchUser(Long id) {
        return userList.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    public List<User> addUser(User user) {
        user.setId(userId);
        userList.add(user);
        return userList;
    }

    public boolean updateUser(Long id, User user) {
        return userList.stream().filter(u -> u.getId().equals(id)).findFirst().
                map(existingUser ->{
                    existingUser.setFirstName(user.getFirstName());
                    existingUser.setLastName(user.getLastName());
                    return true;
                }).orElse(false);
    }
}
