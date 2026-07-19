package com.learning.advancejava.TestDrivenDevelopment.dao;

import com.learning.advancejava.TestDrivenDevelopment.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepositoryImpl implements UserRepository {

    Map<String, User> users = new HashMap<>();
    @Override
    public boolean save(User user) {
        boolean isUserAdded = false;
        if(!users.containsKey(user.getUserId())){
            users.put(user.getUserId(),user);
            isUserAdded = true;
        }
        return isUserAdded;
    }
}
