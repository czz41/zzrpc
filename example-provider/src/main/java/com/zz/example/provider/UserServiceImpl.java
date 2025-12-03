package com.zz.example.provider;

import com.zz.example.common.model.User;
import com.zz.example.common.service.UserService;

public class UserServiceImpl implements UserService {
    @Override
    public User getUser(User user) {
        System.out.println("example-provider下的UserServiceImpl运行了");
        return user;
    }
}
