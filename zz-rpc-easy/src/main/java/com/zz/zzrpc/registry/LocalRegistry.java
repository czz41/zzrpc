package com.zz.zzrpc.registry;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LocalRegistry {
    //服务名：通常为服务接口的全限定名
    //建一个映射服务名和实现类的Class对象注册表
    private static final Map<String,Class<?>> registry=new ConcurrentHashMap<>();

    //把服务名称和实现类注册进注册表
    public static void register(String serviceNmae,Class<?> implClass){
        registry.put(serviceNmae, implClass);
    }

    //根据服务名称获取实现类
    public static Class<?> get(String serviceName){
        return registry.get(serviceName);
    }

    //根据服务名称删除注册表
    public static void remove(String serviceName){
        registry.remove(serviceName);
    }
}
