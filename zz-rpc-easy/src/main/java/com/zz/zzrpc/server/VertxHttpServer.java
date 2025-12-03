package com.zz.zzrpc.server;

import io.vertx.core.Vertx;

import java.sql.SQLOutput;

public class VertxHttpServer implements HttpServer{
    @Override
    public void dostart(int  port) {
        Vertx vertx = Vertx.vertx();

        // 创建 HTTP 服务器
        io.vertx.core.http.HttpServer server = vertx.createHttpServer();

        // 监听端口
        server.requestHandler(new HttpServerHandler());

        server.listen(port, result -> {
            if (result.succeeded()) {
                System.out.println("Server is now listening on port " + port);
            } else {
                System.out.println("Failed to start server" + result.cause());
            }
        });
    }
}
