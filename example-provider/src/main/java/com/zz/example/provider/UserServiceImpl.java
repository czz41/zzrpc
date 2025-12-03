package com.zz.example.provider;

import com.zz.example.common.model.User;
import com.zz.example.common.service.UserService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UserServiceImpl implements UserService {
    @Override
    public String getUserName(User user) {
        log.info("example-provider下的UserServiceImpl运行了");
        return "用户名："+user.getName();
    }
}
