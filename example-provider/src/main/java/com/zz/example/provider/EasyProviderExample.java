package com.zz.example.provider;

import com.zz.example.common.service.UserService;
import com.zz.zzrpc.registry.LocalRegistry;
import com.zz.zzrpc.server.HttpServer;
import com.zz.zzrpc.server.VertxHttpServer;

public class EasyProviderExample {
    public static void main(String[] args) {
        //将服务注册到本地注册中心
        LocalRegistry.register(UserService.class.getName(), UserServiceImpl.class);
        //启动web服务
        HttpServer httpServer = new VertxHttpServer();
        httpServer.dostart(8080);
    }
}
