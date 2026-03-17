package com.hupt.littleneo.dto;

public class AuthResponse {

    private boolean success;
    private String message;
    private Long userId;
    private String username;
    private String email;
    private boolean authenticated;


    public AuthResponse() {

    }

    public AuthResponse(boolean success, String message, Long userId, String username, String email, boolean authenticated) {
        this.success = success;
        this.message = message;
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.authenticated = authenticated;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public static AuthResponse returnWrong(int errorNumber){
        AuthResponse temp=null;
        if (errorNumber==1)
            temp=new AuthResponse(false,"Mail already exists",-1L,"","",false);
        if (errorNumber==2)
            temp=new AuthResponse(false,"Username already exists",-1L,"","",false);
        if (errorNumber==3)
            temp=new AuthResponse(false,"User cannot be found",-1L,"","",false);
        if (errorNumber==4)
            temp=new AuthResponse(false,"Wrong password",-1L,"","",false);
        return temp;
    }
}