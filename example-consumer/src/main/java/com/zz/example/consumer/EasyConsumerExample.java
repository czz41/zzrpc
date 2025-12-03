package com.zz.example.consumer;

import com.zz.example.common.model.User;
import com.zz.example.common.service.UserService;
import com.zz.zzrpc.proxy.ServiceProxyFactory;

public class EasyConsumerExample {
    public static void main(String[] args) {
        UserService userService = ServiceProxyFactory.getProxy(UserService.class);

        User user=new User();
        user.setName("zz");
        User result = userService.getUser(user);
        if(result!=null)
        {
            System.out.println(result.getName());
        }
        else
        {
            System.out.println("获取用户名失败");
        }
    }
}
