package com.zz.example.consumer;

import com.zz.example.common.model.User;
import com.zz.example.common.service.UserService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class EasyConsumerExample {
    public static void main(String[] args) {
        log.info("example-consumer运行了");
        UserService userService = null;
        User user=new User();
        user.setName("zz");
        String result = userService.getUserName(user);
        if(result!=null)
        {
            System.out.println(result);
        }
        else
        {
            System.out.println("获取用户名失败");
        }
    }
}
