package com.learning.advancejava.TestDrivenDevelopment.dao;

import com.learning.advancejava.TestDrivenDevelopment.model.User;

public interface UserRepository {
     boolean save(User user);
}
