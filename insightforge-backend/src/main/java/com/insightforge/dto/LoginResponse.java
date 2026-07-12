package com.insightforge.dto;

//用来返回给前端的登录响应数据
public class LoginResponse {

    private String token;//JWT令牌
    private String username;//用户名
    private String nickname;//昵称

    public LoginResponse(String token, String username, String nickname) {
        this.token = token;
        this.username = username;
        this.nickname = nickname;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public String getNickname() {
        return nickname;
    }
}
